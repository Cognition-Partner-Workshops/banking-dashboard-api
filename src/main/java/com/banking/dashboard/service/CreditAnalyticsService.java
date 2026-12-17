package com.banking.dashboard.service;

import com.banking.dashboard.dto.CreditCardUtilizationDto;
import com.banking.dashboard.dto.LoanRiskSummaryDto;
import com.banking.dashboard.mapper.CreditCardUtilizationMapper;
import com.banking.dashboard.mapper.LoanRiskSummaryMapper;
import com.banking.dashboard.repository.CreditCardUtilizationRepository;
import com.banking.dashboard.repository.LoanRiskSummaryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreditAnalyticsService {

    private final LoanRiskSummaryRepository loanRiskSummaryRepository;
    private final CreditCardUtilizationRepository creditCardUtilizationRepository;
    private final LoanRiskSummaryMapper loanRiskSummaryMapper;
    private final CreditCardUtilizationMapper creditCardUtilizationMapper;

    public CreditAnalyticsService(LoanRiskSummaryRepository loanRiskSummaryRepository,
                                  CreditCardUtilizationRepository creditCardUtilizationRepository,
                                  LoanRiskSummaryMapper loanRiskSummaryMapper,
                                  CreditCardUtilizationMapper creditCardUtilizationMapper) {
        this.loanRiskSummaryRepository = loanRiskSummaryRepository;
        this.creditCardUtilizationRepository = creditCardUtilizationRepository;
        this.loanRiskSummaryMapper = loanRiskSummaryMapper;
        this.creditCardUtilizationMapper = creditCardUtilizationMapper;
    }

    public List<LoanRiskSummaryDto> getLoanRiskSummary() {
        return loanRiskSummaryRepository.findAll().stream()
                .map(loanRiskSummaryMapper::toBo)
                .map(loanRiskSummaryMapper::toDto)
                .toList();
    }

    public List<CreditCardUtilizationDto> getCreditCardUtilization() {
        return creditCardUtilizationRepository.findAll().stream()
                .map(creditCardUtilizationMapper::toBo)
                .map(creditCardUtilizationMapper::toDto)
                .toList();
    }
}
