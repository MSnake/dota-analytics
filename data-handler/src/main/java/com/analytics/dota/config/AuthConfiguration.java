package com.analytics.dota.config;

import com.analytics.dota.auth.basic.BasicAuthUserDetailsService;
import com.analytics.dota.auth.handler.RestAccessDeniedHandler;
import com.analytics.dota.auth.handler.RestAuthenticationEntryPoint;
import com.analytics.dota.db.model.auth.UserRoleType;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Optional;

@Configuration
@EnableWebSecurity
public class AuthConfiguration {

    private final BasicAuthUserDetailsService basicAuthUserDetailsService;
    private final RestAccessDeniedHandler restAccessDeniedHandler;
    private final RestAuthenticationEntryPoint restAuthenticationEntryPoint;

    public AuthConfiguration(BasicAuthUserDetailsService basicAuthUserDetailsService, RestAccessDeniedHandler restAccessDeniedHandler,
                             RestAuthenticationEntryPoint restAuthenticationEntryPoint) {
        this.basicAuthUserDetailsService = basicAuthUserDetailsService;
        this.restAccessDeniedHandler = restAccessDeniedHandler;
        this.restAuthenticationEntryPoint = restAuthenticationEntryPoint;
    }

    @Bean
    @ConditionalOnProperty(prefix = "auth", name = "enabled", havingValue = "false")
    public SecurityFilterChain fullPermitFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(eh -> eh.accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint))
                .addFilterAfter(apiKeyAuthFilter, ApiKeyAuthFilter.class)
                .authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll());
        return http.build();
    }

    @Bean
    @ConditionalOnProperty(prefix = "auth", name = "enabled", havingValue = "true")
    public SecurityFilterChain basicFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(eh -> eh.accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint))
                .userDetailsService(basicAuthUserDetailsService)
                .authorizeHttpRequests(authorize -> authorize.anyRequest().hasRole(UserRoleType.ADMIN.name()))
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
