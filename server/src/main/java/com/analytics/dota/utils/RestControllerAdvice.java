package com.analytics.dota.utils;

import com.analytics.dota.utils.exceptions.DotaAnalyticAuthenticationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Перехватчик исключений возникших в контроллерах
 */
@Slf4j
@ControllerAdvice
public class RestControllerAdvice {

    /**
     * Перехватывание исключения типа ApiTestException
     *
     * @param analyticsDotaException исключение
     * @return структура, описывающая исключение, http-статус
     */
    @ExceptionHandler(AnalyticsDotaException.class)
    public ResponseEntity<ExceptionJSONInfo> handleException(AnalyticsDotaException analyticsDotaException) {
        log.error(analyticsDotaException.toString(), analyticsDotaException);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ExceptionJSONInfo(analyticsDotaException));
    }

    /**
     * Перехватывание исключения типа NotFoundException
     *
     * @param notFoundException исключение
     * @return структура, описывающая исключение, http-статус
     */
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionJSONInfo> handleException(NotFoundException notFoundException) {
        log.error(notFoundException.toString(), notFoundException);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ExceptionJSONInfo(notFoundException));
    }

    /**
     * Перехватывание исключения типа ValidationException
     *
     * @param validationException исключение
     * @return структура, описывающая исключение, http-статус
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ExceptionJSONInfo> handleException(ValidationException validationException) {
        log.error(validationException.toString(), validationException);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ExceptionJSONInfo(validationException));
    }

    /**
     * Перехватывание исключения типа DotaAnalyticAuthenticationException
     *
     * @param dotaAnalyticAuthenticationException исключение
     * @return структура, описывающая исключение, http-статус
     */
    @ExceptionHandler(DotaAnalyticAuthenticationException.class)
    public ResponseEntity<ExceptionJSONInfo> handleException(DotaAnalyticAuthenticationException dotaAnalyticAuthenticationException) {
        log.error(dotaAnalyticAuthenticationException.toString(), dotaAnalyticAuthenticationException);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ExceptionJSONInfo(dotaAnalyticAuthenticationException));
    }

    /**
     * Перехватывание исключения типа Throwable
     *
     * @param throwable исключение
     * @return структура, описывающая исключение, http-статус
     */
    @ExceptionHandler(Throwable.class)
    public ResponseEntity<ExceptionJSONInfo> handleException(Throwable throwable) {
        log.error(throwable.toString(), throwable);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ExceptionJSONInfo(throwable));
    }
}
