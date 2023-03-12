package com.analytics.dota.utils;

public class AnalyticsDotaException extends RuntimeException {
    public AnalyticsDotaException() {
    }

    public AnalyticsDotaException(String message) {
        super(message);
    }

    public AnalyticsDotaException(String message, Throwable cause) {
        super(message, cause);
    }

    public AnalyticsDotaException(Throwable cause) {
        super(cause);
    }

    public AnalyticsDotaException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
