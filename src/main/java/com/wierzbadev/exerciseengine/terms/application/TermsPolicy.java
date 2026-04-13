package com.wierzbadev.exerciseengine.terms.application;

public interface TermsPolicy {
    boolean hasAccepted(String keycloakId);
    void invalidateCache(String keycloakId);
}
