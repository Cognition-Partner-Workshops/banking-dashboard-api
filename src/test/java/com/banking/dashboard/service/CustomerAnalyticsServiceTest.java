package com.banking.dashboard.service;

import com.banking.dashboard.dto.CustomerPortfolioDto;
import com.banking.dashboard.entity.CustomerPortfolio;
import com.banking.dashboard.exception.InvalidRequestException;
import com.banking.dashboard.mapper.CustomerPortfolioMapper;
import com.banking.dashboard.mapper.TopCustomerAumMapper;
import com.banking.dashboard.repository.CustomerPortfolioRepository;
import com.banking.dashboard.repository.TopCustomerAumRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class CustomerAnalyticsServiceTest {

    private CustomerPortfolioRepository customerPortfolioRepository;
    private TopCustomerAumRepository topCustomerAumRepository;
    private CustomerAnalyticsService service;

    @BeforeEach
    void setUp() {
        customerPortfolioRepository = mock(CustomerPortfolioRepository.class);
        topCustomerAumRepository = mock(TopCustomerAumRepository.class);
        service = new CustomerAnalyticsService(customerPortfolioRepository, topCustomerAumRepository,
                mock(CustomerPortfolioMapper.class), mock(TopCustomerAumMapper.class));
    }

    @Test
    void topCustomers_normalizesTier() {
        service.getTopCustomers(" gold ");

        verify(topCustomerAumRepository).findByTier("GOLD");
    }

    @Test
    void topCustomers_rejectsUnknownTier() {
        assertThatThrownBy(() -> service.getTopCustomers("' OR 1=1 --"))
                .isInstanceOf(InvalidRequestException.class);
        verifyNoInteractions(topCustomerAumRepository);
    }

    @Test
    void customerPortfolio_rejectsUnknownTierInsteadOfReturningEverything() {
        assertThatThrownBy(() -> service.getCustomerPortfolios("DIAMOND"))
                .isInstanceOf(InvalidRequestException.class);
        verifyNoInteractions(customerPortfolioRepository);
    }

    @Test
    void customerPortfolio_filtersByTierThreshold() {
        CustomerPortfolio rich = new CustomerPortfolio();
        rich.setTotalDepositBalance(new BigDecimal("600000"));
        CustomerPortfolio modest = new CustomerPortfolio();
        modest.setTotalDepositBalance(new BigDecimal("1000"));
        when(customerPortfolioRepository.findAll()).thenReturn(List.of(rich, modest));

        List<CustomerPortfolioDto> result = service.getCustomerPortfolios("platinum");

        assertThat(result).hasSize(1);
    }
}
