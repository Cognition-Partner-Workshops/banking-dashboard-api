package com.banking.dashboard.service;

import com.banking.dashboard.entity.MonthlyTransactionVolume;
import com.banking.dashboard.repository.MonthlyTransactionVolumeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionAnalyticsService {

    private final MonthlyTransactionVolumeRepository monthlyTransactionVolumeRepository;

    public TransactionAnalyticsService(MonthlyTransactionVolumeRepository monthlyTransactionVolumeRepository) {
        this.monthlyTransactionVolumeRepository = monthlyTransactionVolumeRepository;
    }

    public List<MonthlyTransactionVolume> getMonthlyTransactionVolume() {
        return monthlyTransactionVolumeRepository.findAll();
    }
}
