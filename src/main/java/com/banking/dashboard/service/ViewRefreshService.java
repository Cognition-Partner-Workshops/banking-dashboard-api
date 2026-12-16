package com.banking.dashboard.service;

import com.banking.dashboard.exception.RefreshInProgressException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.concurrent.locks.ReentrantLock;

@Service
public class ViewRefreshService {

    @PersistenceContext
    private EntityManager entityManager;

    private final TransactionTemplate transactionTemplate;
    private final ReentrantLock refreshLock = new ReentrantLock();

    public ViewRefreshService(PlatformTransactionManager transactionManager) {
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }

    public void refreshAllViews() {
        if (!refreshLock.tryLock()) {
            throw new RefreshInProgressException();
        }
        try {
            transactionTemplate.executeWithoutResult(status ->
                    entityManager.createNativeQuery("SELECT banking.refresh_all_views()").getSingleResult());
        } finally {
            refreshLock.unlock();
        }
    }
}
