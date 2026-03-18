package com.wierzbadev.exerciseengine.integration.cleaner;

import com.wierzbadev.exerciseengine.analytics.infrastructure.cleaner.AnalyticsCleaner;
import com.wierzbadev.exerciseengine.billing.infrastructure.cleaner.BillingCleaner;
import com.wierzbadev.exerciseengine.common.application.DeleteUserDataUseCase;
import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.context.annotation.Bean;

import java.util.List;

import static org.mockito.Mockito.verify;

@SpringBootTest
public class DeleteUserDataIntegrationTest {
    @Autowired
    DeleteUserDataUseCase useCase;

    @Autowired
    private AnalyticsCleaner analyticsCleaner;

    @Autowired
    private BillingCleaner billingCleaner;

}
