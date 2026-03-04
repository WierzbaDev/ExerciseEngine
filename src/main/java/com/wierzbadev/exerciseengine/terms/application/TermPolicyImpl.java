package com.wierzbadev.exerciseengine.terms.application;

import org.springframework.stereotype.Service;

@Service
public class TermPolicyImpl implements TermsPolicy{

    @Override
    public boolean hasAccepted(String keycloakId) {
        return true;
    }
}
