package com.banking.dashboard.service;

import com.banking.dashboard.dto.CustomerPortfolioDto;
import com.banking.dashboard.dto.TopCustomerAumDto;
import com.banking.dashboard.mapper.CustomerPortfolioMapper;
import com.banking.dashboard.mapper.TopCustomerAumMapper;
import com.banking.dashboard.repository.CustomerPortfolioRepository;
import com.banking.dashboard.repository.TopCustomerAumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerAnalyticsService {

    private final CustomerPortfolioRepository customerPortfolioRepository;
    private final TopCustomerAumRepository topCustomerAumRepository;
    private final CustomerPortfolioMapper customerPortfolioMapper;
    private final TopCustomerAumMapper topCustomerAumMapper;

    public CustomerAnalyticsService(CustomerPortfolioRepository customerPortfolioRepository,
                                    TopCustomerAumRepository topCustomerAumRepository,
                                    CustomerPortfolioMapper customerPortfolioMapper,
                                    TopCustomerAumMapper topCustomerAumMapper) {
        this.customerPortfolioRepository = customerPortfolioRepository;
        this.topCustomerAumRepository = topCustomerAumRepository;
        this.customerPortfolioMapper = customerPortfolioMapper;
        this.topCustomerAumMapper = topCustomerAumMapper;
    }

    public List<CustomerPortfolioDto> getCustomerPortfolios(String tier) {
        if (tier == null || tier.isBlank()) {
            return customerPortfolioRepository.findAll().stream()
                    .map(customerPortfolioMapper::toBo)
                    .map(customerPortfolioMapper::toDto)
                    .toList();
        }
        CustomerTier customerTier = CustomerTier.fromParameter(tier);
        return customerPortfolioRepository.findAll().stream()
                .filter(cp -> customerTier.includesDepositBalance(cp.getTotalDepositBalance()))
                .map(customerPortfolioMapper::toBo)
                .map(customerPortfolioMapper::toDto)
                .toList();
    }

    public List<TopCustomerAumDto> getTopCustomers(String tier) {
        if (tier == null || tier.isBlank()) {
            return topCustomerAumRepository.findAll().stream()
                    .map(topCustomerAumMapper::toBo)
                    .map(topCustomerAumMapper::toDto)
                    .toList();
        }
        return topCustomerAumRepository.findByTier(CustomerTier.fromParameter(tier).name()).stream()
                .map(topCustomerAumMapper::toBo)
                .map(topCustomerAumMapper::toDto)
                .toList();
    }
}
