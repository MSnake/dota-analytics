package com.analytics.dota.utils.exceptions;

public class OpenDotaEmptyResponseException extends RuntimeException {
    public OpenDotaEmptyResponseException() {
    }

    public OpenDotaEmptyResponseException(String message) {
        super(message);
    }

    public OpenDotaEmptyResponseException(String message, Throwable cause) {
        super(message, cause);
    }

    public OpenDotaEmptyResponseException(Throwable cause) {
        super(cause);
    }

    public OpenDotaEmptyResponseException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
