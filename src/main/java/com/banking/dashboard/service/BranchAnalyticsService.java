package com.banking.dashboard.service;

import com.banking.dashboard.dto.BranchPerformanceDto;
import com.banking.dashboard.mapper.BranchPerformanceMapper;
import com.banking.dashboard.repository.BranchPerformanceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BranchAnalyticsService {

    private final BranchPerformanceRepository branchPerformanceRepository;
    private final BranchPerformanceMapper branchPerformanceMapper;

    public BranchAnalyticsService(BranchPerformanceRepository branchPerformanceRepository,
                                  BranchPerformanceMapper branchPerformanceMapper) {
        this.branchPerformanceRepository = branchPerformanceRepository;
        this.branchPerformanceMapper = branchPerformanceMapper;
    }

    public List<BranchPerformanceDto> getBranchPerformance(BigDecimal minDeposits) {
        return branchPerformanceRepository.findAll().stream()
                .filter(bp -> minDeposits == null
                        || (bp.getTotalDeposits() != null && bp.getTotalDeposits().compareTo(minDeposits) >= 0))
                .map(branchPerformanceMapper::toBo)
                .map(branchPerformanceMapper::toDto)
                .toList();
    }
}
