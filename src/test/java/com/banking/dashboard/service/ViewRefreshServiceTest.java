package com.banking.dashboard.service;

import com.banking.dashboard.exception.RefreshInProgressException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ViewRefreshServiceTest {

    @Test
    void concurrentRefreshIsRejected() throws Exception {
        CountDownLatch started = new CountDownLatch(1);
        CountDownLatch release = new CountDownLatch(1);
        Query query = mock(Query.class);
        when(query.getSingleResult()).thenAnswer(invocation -> {
            started.countDown();
            release.await(5, TimeUnit.SECONDS);
            return null;
        });
        EntityManager entityManager = mock(EntityManager.class);
        when(entityManager.createNativeQuery(anyString())).thenReturn(query);

        ViewRefreshService service = new ViewRefreshService(mock(PlatformTransactionManager.class));
        ReflectionTestUtils.setField(service, "entityManager", entityManager);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            Future<?> first = executor.submit(service::refreshAllViews);
            started.await(5, TimeUnit.SECONDS);

            assertThatThrownBy(service::refreshAllViews).isInstanceOf(RefreshInProgressException.class);

            release.countDown();
            first.get(5, TimeUnit.SECONDS);
        } finally {
            executor.shutdownNow();
        }
    }
}
