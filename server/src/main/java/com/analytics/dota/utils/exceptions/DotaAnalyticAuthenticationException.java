package com.analytics.dota.utils.exceptions;

import org.springframework.security.core.AuthenticationException;

public class DotaAnalyticAuthenticationException extends AuthenticationException {

    public DotaAnalyticAuthenticationException(String msg, Throwable cause) {
        super(msg, cause);
    }

    public DotaAnalyticAuthenticationException(String msg) {
        super(msg);
    }
}
