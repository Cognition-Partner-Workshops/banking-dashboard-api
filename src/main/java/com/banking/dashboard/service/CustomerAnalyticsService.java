package com.banking.dashboard.service;

import com.banking.dashboard.entity.CustomerPortfolio;
import com.banking.dashboard.entity.TopCustomerAum;
import com.banking.dashboard.repository.CustomerPortfolioRepository;
import com.banking.dashboard.repository.TopCustomerAumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerAnalyticsService {

    private final CustomerPortfolioRepository customerPortfolioRepository;
    private final TopCustomerAumRepository topCustomerAumRepository;

    public CustomerAnalyticsService(CustomerPortfolioRepository customerPortfolioRepository,
                                    TopCustomerAumRepository topCustomerAumRepository) {
        this.customerPortfolioRepository = customerPortfolioRepository;
        this.topCustomerAumRepository = topCustomerAumRepository;
    }

    public List<CustomerPortfolio> getCustomerPortfolios(String tier) {
        if (tier == null || tier.isBlank()) {
            return customerPortfolioRepository.findAll();
        }
        CustomerTier customerTier = CustomerTier.fromParameter(tier);
        return customerPortfolioRepository.findAll().stream()
                .filter(cp -> customerTier.includesDepositBalance(cp.getTotalDepositBalance()))
                .toList();
    }

    public List<TopCustomerAum> getTopCustomers(String tier) {
        if (tier == null || tier.isBlank()) {
            return topCustomerAumRepository.findAll();
        }
        return topCustomerAumRepository.findByTier(CustomerTier.fromParameter(tier).name());
    }
}
