package com.banking.dashboard.service;

import com.banking.dashboard.entity.BranchPerformance;
import com.banking.dashboard.repository.BranchPerformanceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BranchAnalyticsService {

    private final BranchPerformanceRepository branchPerformanceRepository;

    public BranchAnalyticsService(BranchPerformanceRepository branchPerformanceRepository) {
        this.branchPerformanceRepository = branchPerformanceRepository;
    }

    public List<BranchPerformance> getBranchPerformance(BigDecimal minDeposits) {
        List<BranchPerformance> all = branchPerformanceRepository.findAll();
        if (minDeposits == null) {
            return all;
        }
        return all.stream()
                .filter(bp -> bp.getTotalDeposits() != null && bp.getTotalDeposits().compareTo(minDeposits) >= 0)
                .toList();
    }
}
