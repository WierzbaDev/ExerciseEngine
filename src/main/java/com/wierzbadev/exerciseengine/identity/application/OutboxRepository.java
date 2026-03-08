package com.wierzbadev.exerciseengine.identity.application;

import java.util.List;

public interface OutboxRepository {
    void save(OutboxUserEvent event);
}
