package com.jas.erp.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Configuration
public class KyriaAuthenticatorImpl implements KyriaAuthenticator{
    private static final Logger log = LoggerFactory.getLogger(KyriaAuthenticatorImpl.class);

    @Override
    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!(authentication instanceof AnonymousAuthenticationToken)) {
            String currentUserName = authentication.getName();
            log.info("authentication user  {} ", currentUserName);
            return currentUserName;
        }
        return null;
    }
}
