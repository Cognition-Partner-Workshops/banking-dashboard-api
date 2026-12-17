package com.banking.dashboard.service;

import com.banking.dashboard.entity.BranchPerformance;
import com.banking.dashboard.mapper.BranchPerformanceMapper;
import com.banking.dashboard.repository.BranchPerformanceRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BranchAnalyticsServiceTest {

    private final BranchPerformanceRepository repository = mock(BranchPerformanceRepository.class);
    private final BranchAnalyticsService service = new BranchAnalyticsService(repository,
            mock(BranchPerformanceMapper.class));

    @Test
    void filtersByMinimumDepositsAndSkipsMissingTotals() {
        BranchPerformance large = branch(new BigDecimal("2000000"));
        BranchPerformance small = branch(new BigDecimal("1000"));
        BranchPerformance unknown = branch(null);
        when(repository.findAll()).thenReturn(List.of(large, small, unknown));

        assertThat(service.getBranchPerformance(new BigDecimal("100000"))).hasSize(1);
        assertThat(service.getBranchPerformance(null)).hasSize(3);
    }

    private static BranchPerformance branch(BigDecimal totalDeposits) {
        BranchPerformance branch = new BranchPerformance();
        branch.setTotalDeposits(totalDeposits);
        return branch;
    }
}
