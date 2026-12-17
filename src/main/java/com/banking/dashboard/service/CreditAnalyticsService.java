package com.banking.dashboard.service;

import com.banking.dashboard.entity.CreditCardUtilization;
import com.banking.dashboard.entity.LoanRiskSummary;
import com.banking.dashboard.repository.CreditCardUtilizationRepository;
import com.banking.dashboard.repository.LoanRiskSummaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditAnalyticsService {

    private final LoanRiskSummaryRepository loanRiskSummaryRepository;
    private final CreditCardUtilizationRepository creditCardUtilizationRepository;

    public CreditAnalyticsService(LoanRiskSummaryRepository loanRiskSummaryRepository,
                                  CreditCardUtilizationRepository creditCardUtilizationRepository) {
        this.loanRiskSummaryRepository = loanRiskSummaryRepository;
        this.creditCardUtilizationRepository = creditCardUtilizationRepository;
    }

    public List<LoanRiskSummary> getLoanRiskSummary() {
        return loanRiskSummaryRepository.findAll();
    }

    public List<CreditCardUtilization> getCreditCardUtilization() {
        return creditCardUtilizationRepository.findAll();
    }
}
