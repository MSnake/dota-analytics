package com.analytics.dota.auth;

import com.analytics.dota.auth.apikey.ApiKeyAuthFilter;
import com.analytics.dota.auth.apikey.ApiKeyAuthManager;
import com.analytics.dota.auth.basic.BasicAuthUserDetailsService;
import com.analytics.dota.auth.handler.RestAccessDeniedHandler;
import com.analytics.dota.auth.handler.RestAuthenticationEntryPoint;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Optional;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class AuthConfiguration {
    private static final String API_KEY_AUTH_HEADER_NAME = "API_KEY";
    private final BasicAuthUserDetailsService basicAuthUserDetailsService;
    private final RestAccessDeniedHandler restAccessDeniedHandler;
    private final RestAuthenticationEntryPoint restAuthenticationEntryPoint;
    private final ApiKeyAuthFilter apiKeyAuthFilter;

    public AuthConfiguration(BasicAuthUserDetailsService basicAuthUserDetailsService, ApiKeyAuthManager apiKeyAuthManager,
                             RestAccessDeniedHandler restAccessDeniedHandler, RestAuthenticationEntryPoint restAuthenticationEntryPoint) {
        this.basicAuthUserDetailsService = basicAuthUserDetailsService;
        this.restAccessDeniedHandler = restAccessDeniedHandler;
        this.restAuthenticationEntryPoint = restAuthenticationEntryPoint;
        apiKeyAuthFilter = new ApiKeyAuthFilter(API_KEY_AUTH_HEADER_NAME);
        apiKeyAuthFilter.setAuthenticationManager(apiKeyAuthManager);
    }

    @Bean
    @Order(1)
    public SecurityFilterChain basicFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher((HttpServletRequest request) ->
                        Optional.ofNullable(request.getHeader(HttpHeaders.AUTHORIZATION))
                                .map(h -> h.toLowerCase().startsWith("basic "))
                                .orElse(false))
                .csrf().disable()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .exceptionHandling().accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint)
                .and()
                .userDetailsService(basicAuthUserDetailsService)
                //.addFilterAfter(apiKeyAuthFilter, ApiKeyAuthFilter.class)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/auth/api-key/**").hasRole("ADMIN")
                        .requestMatchers("/file/metadata/**").hasRole("ADMIN")
                        .requestMatchers("/opendota/**").hasRole("ADMIN")
                        .requestMatchers("/data/**").hasRole("ADMIN")
                        .requestMatchers("/user/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST).hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT).hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                        .anyRequest().authenticated())
                .httpBasic(withDefaults());
        return http.build();
    }

    @Bean
    public SecurityFilterChain apiKeyFilterChain(HttpSecurity http) throws Exception {
        http.securityMatcher((HttpServletRequest request) -> Optional.ofNullable(request.getHeader(API_KEY_AUTH_HEADER_NAME)).isPresent())
                .csrf().disable()
                .addFilter(apiKeyAuthFilter)
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .exceptionHandling().accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint)
                .and()
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(HttpMethod.GET, "/event/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/file/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/hero/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/match/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/pro/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/pick-ban/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/statistic/**").authenticated());
        return http.build();
    }
}
