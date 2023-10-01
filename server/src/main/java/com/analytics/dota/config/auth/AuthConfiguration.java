package com.analytics.dota.config.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class AuthConfiguration {
    private static final String API_KEY_AUTH_HEADER_NAME = "API_KEY";

    private final ApiKeyAuthManager apiKeyAuthManager;
    private final RestAccessDeniedHandler restAccessDeniedHandler;
    private final RestAuthenticationEntryPoint restAuthenticationEntryPoint;


    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        ApiKeyAuthFilter filter = new ApiKeyAuthFilter(API_KEY_AUTH_HEADER_NAME);
        filter.setAuthenticationManager(apiKeyAuthManager);
        http.csrf().disable()
                .addFilter(filter)
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/event/**").authenticated()
                        .requestMatchers("/file/**").authenticated()
                        .requestMatchers("/hero/**").authenticated()
                        .requestMatchers("/match/**").authenticated()
                        .requestMatchers("/pro/**").authenticated()
                        .requestMatchers("/pick-ban/**").authenticated()
                        .requestMatchers("/statistic/**").authenticated()
                        .requestMatchers("/opendota/**").authenticated()
                        .requestMatchers("/data/**").authenticated()
                        .anyRequest().permitAll())
                .exceptionHandling().accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint)
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);

        return http.build();
    }

//        http
//                .csrf().disable()
//                .authorizeHttpRequests(requests -> requests
//                        .requestMatchers(HttpMethod.GET, "/", "/static/**", "/index.html", "/api/users/me").permitAll()
//                        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()
//                        .requestMatchers(HttpMethod.GET, "/api/users/login", "/api/users/{username}", "/api/users/logout", "/api/customers", "/api/storages").authenticated()
//                        .requestMatchers(HttpMethod.POST, "/api/customers", "/api/storages").authenticated()
//                        .requestMatchers(HttpMethod.PUT, "/api/customers/{id}", "/api/storages/{id}").authenticated()
//                        .requestMatchers(HttpMethod.DELETE, "/api/users/{id}", "/api/storages/{id}", "/api/customers/{id}").authenticated()
//                        .anyRequest().denyAll())
//                .httpBasic();
//        return http.build();
//    }
//
//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        ApiKeyAuthFilter filter = new ApiKeyAuthFilter(API_KEY_AUTH_HEADER_NAME);
//        filter.setAuthenticationManager(new ApiKeyAuthManager(dataSource, authApiKeyService));
//
//        http.antMatcher("/api/v1/secure").
//                csrf().
//                disable().
//                sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).
//                and()
//                .addFilter(filter)
//                .authorizeRequests()
//                .anyRequest()
//                .authenticated();
//    }
}
