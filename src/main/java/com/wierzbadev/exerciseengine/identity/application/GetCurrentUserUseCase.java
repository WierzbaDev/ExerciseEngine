package com.wierzbadev.exerciseengine.identity.application;

import com.wierzbadev.exerciseengine.billing.application.port.SubscriptionDto;
import com.wierzbadev.exerciseengine.identity.application.port.UserProfilePort;
import com.wierzbadev.exerciseengine.identity.application.port.UserSubscriptionPort;
import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.training.application.adatper.UserProfileDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetCurrentUserUseCase {

    private final UserRepository repository;
    private final UserSubscriptionPort subscriptionPort;
    private final UserProfilePort profilePort;

    @Transactional(readOnly = true)
    public MeResponse execute(String keycloakId) {

        User user = repository.findByKeycloakId(keycloakId);

        SubscriptionDto subscriptionDto = subscriptionPort.getSubscription(keycloakId);

        UserProfileDto userProfileDto = profilePort.getUserProfile(keycloakId)
                .orElse(null);

        return new MeResponse(
                keycloakId,
                user.getUsername().value(),
                user.getEmail().value(),
                userProfileDto,
                subscriptionDto
        );
    }
}
