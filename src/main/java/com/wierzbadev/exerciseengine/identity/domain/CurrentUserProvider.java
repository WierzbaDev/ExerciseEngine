package com.wierzbadev.exerciseengine.identity.domain;

import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;

public interface CurrentUserProvider {
    CurrentIdentity getCurrentIdentity();
}
