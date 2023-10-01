package com.analytics.dota.config.auth;

import com.analytics.dota.utils.ExceptionJSONInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.OutputStream;

@Component
@Slf4j
@RequiredArgsConstructor
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private static final String CONTENT_TYPE_APPLICATION_JSON = "application/json";

    private final ObjectMapper objectMapper;

    @Override
    public void commence(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AuthenticationException e) throws IOException {
        httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        httpServletResponse.setContentType(CONTENT_TYPE_APPLICATION_JSON);
        ExceptionJSONInfo response = new ExceptionJSONInfo();
        response.setMessage(e.getMessage());
        response.setException(e.getClass().getName());
        OutputStream out = httpServletResponse.getOutputStream();
        objectMapper.writeValue(out, response);
        out.flush();
    }
}

