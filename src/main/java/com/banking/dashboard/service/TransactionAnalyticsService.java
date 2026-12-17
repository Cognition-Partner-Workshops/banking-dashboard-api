package com.banking.dashboard.service;

import com.banking.dashboard.dto.MonthlyTransactionVolumeDto;
import com.banking.dashboard.mapper.MonthlyTransactionVolumeMapper;
import com.banking.dashboard.repository.MonthlyTransactionVolumeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionAnalyticsService {

    private final MonthlyTransactionVolumeRepository monthlyTransactionVolumeRepository;
    private final MonthlyTransactionVolumeMapper monthlyTransactionVolumeMapper;

    public TransactionAnalyticsService(MonthlyTransactionVolumeRepository monthlyTransactionVolumeRepository,
                                       MonthlyTransactionVolumeMapper monthlyTransactionVolumeMapper) {
        this.monthlyTransactionVolumeRepository = monthlyTransactionVolumeRepository;
        this.monthlyTransactionVolumeMapper = monthlyTransactionVolumeMapper;
    }

    public List<MonthlyTransactionVolumeDto> getMonthlyTransactionVolume() {
        return monthlyTransactionVolumeRepository.findAll().stream()
                .map(monthlyTransactionVolumeMapper::toBo)
                .map(monthlyTransactionVolumeMapper::toDto)
                .toList();
    }
}
