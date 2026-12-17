package com.banking.dashboard.mapper;

import com.banking.dashboard.bo.CustomerPortfolioBo;
import com.banking.dashboard.dto.CustomerPortfolioDto;
import com.banking.dashboard.entity.CustomerPortfolio;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class MapperChainTest {

    private final CustomerPortfolioMapper mapper = new CustomerPortfolioMapperImpl();

    @Test
    void entityToBoToDtoPreservesValues() {
        CustomerPortfolio entity = new CustomerPortfolio();
        entity.setCustomerId(7);
        entity.setCustomerName("John Doe");
        entity.setEmail("john@example.com");
        entity.setTotalDepositBalance(new BigDecimal("50000"));

        CustomerPortfolioBo bo = mapper.toBo(entity);
        CustomerPortfolioDto dto = mapper.toDto(bo);

        assertThat(dto.customerId()).isEqualTo(7);
        assertThat(dto.customerName()).isEqualTo("John Doe");
        assertThat(dto.totalDepositBalance()).isEqualByComparingTo("50000");
    }
}
