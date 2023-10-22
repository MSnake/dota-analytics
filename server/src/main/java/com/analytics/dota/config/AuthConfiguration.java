package com.analytics.dota.config;

import com.analytics.dota.auth.apikey.ApiKeyAuthFilter;
import com.analytics.dota.auth.apikey.ApiKeyAuthManager;
import com.analytics.dota.auth.basic.BasicAuthUserDetailsService;
import com.analytics.dota.auth.handler.RestAccessDeniedHandler;
import com.analytics.dota.auth.handler.RestAuthenticationEntryPoint;
import com.analytics.dota.db.model.auth.UserRoleType;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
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
    private static final String API_KEY_AUTH_HEADER_NAME = "API_KEY";
    private static final String BASIC_AUTH_PREFIX = "basic ";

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
    @Order(1)
    @ConditionalOnProperty(prefix = "auth", name = "enabled", havingValue = "true")
    public SecurityFilterChain basicFilterChain(HttpSecurity http) throws Exception {
        http
//                .securityMatcher((HttpServletRequest request) ->
//                        Optional.ofNullable(request.getHeader(HttpHeaders.AUTHORIZATION))
//                                .map(h -> h.toLowerCase().startsWith(BASIC_AUTH_PREFIX))
//                                .orElse(false))
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(eh -> eh.accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint))
                .userDetailsService(basicAuthUserDetailsService)
                .addFilterAfter(apiKeyAuthFilter, ApiKeyAuthFilter.class)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/auth/**").hasRole(UserRoleType.ADMIN.name())
                        .requestMatchers("/file/metadata/**").hasRole(UserRoleType.ADMIN.name())
                        .requestMatchers("/data/**").hasRole(UserRoleType.ADMIN.name())
                        .requestMatchers("/user/**").hasRole(UserRoleType.ADMIN.name())
                        .requestMatchers(HttpMethod.POST).hasRole(UserRoleType.ADMIN.name())
                        .requestMatchers(HttpMethod.PUT).hasRole(UserRoleType.ADMIN.name())
                        .requestMatchers(HttpMethod.DELETE).hasRole(UserRoleType.ADMIN.name())
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    @ConditionalOnProperty(prefix = "auth", name = "enabled", havingValue = "true")
    public SecurityFilterChain apiKeyFilterChain(HttpSecurity http) throws Exception {
        http.securityMatcher((HttpServletRequest request) -> Optional.ofNullable(request.getHeader(API_KEY_AUTH_HEADER_NAME)).isPresent())
                .csrf(AbstractHttpConfigurer::disable)
                .addFilter(apiKeyAuthFilter)
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling(eh -> eh.accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint))
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(HttpMethod.GET, "/event/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/item/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/file/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/hero/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/match/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/pro/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/pick-ban/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/statistic/**").authenticated()
                        .anyRequest().authenticated());
        return http.build();
    }

//    @Bean
//    @Order(1)
//    public SecurityFilterChain basicFilterChain(HttpSecurity http) throws Exception {
//        http
//                .securityMatcher((HttpServletRequest request) ->
//                        Optional.ofNullable(request.getHeader(HttpHeaders.AUTHORIZATION))
//                                .map(h -> h.toLowerCase().startsWith("basic "))
//                                .orElse(false))
//                .csrf().disable()
//                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//                .and()
//                .exceptionHandling().accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint)
//                .and()
//                .userDetailsService(basicAuthUserDetailsService)
//                //.addFilterAfter(apiKeyAuthFilter, ApiKeyAuthFilter.class)
//                .authorizeHttpRequests(authorize -> authorize
//                        .requestMatchers("/auth/api-key/**").hasRole("ADMIN")
//                        .requestMatchers("/file/metadata/**").hasRole("ADMIN")
//                        .requestMatchers("/opendota/**").hasRole("ADMIN")
//                        .requestMatchers("/data/**").hasRole("ADMIN")
//                        .requestMatchers("/user/**").hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.POST).hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.PUT).hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
//                        .anyRequest().authenticated())
//                .httpBasic(withDefaults());
//        return http.build();
//    }
//
//    @Bean
//    public SecurityFilterChain apiKeyFilterChain(HttpSecurity http) throws Exception {
//        http.securityMatcher((HttpServletRequest request) -> Optional.ofNullable(request.getHeader(API_KEY_AUTH_HEADER_NAME)).isPresent())
//                .csrf().disable()
//                .addFilter(apiKeyAuthFilter)
//                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//                .and()
//                .exceptionHandling().accessDeniedHandler(restAccessDeniedHandler).authenticationEntryPoint(restAuthenticationEntryPoint)
//                .and()
//                .authorizeHttpRequests(requests -> requests
//                        .requestMatchers(HttpMethod.GET, "/event/**").authenticated()
//                        .requestMatchers(HttpMethod.GET, "/file/**").authenticated()
//                        .requestMatchers(HttpMethod.GET, "/hero/**").authenticated()
//                        .requestMatchers(HttpMethod.GET, "/match/**").authenticated()
//                        .requestMatchers(HttpMethod.GET, "/pro/**").authenticated()
//                        .requestMatchers(HttpMethod.GET, "/pick-ban/**").authenticated()
//                        .requestMatchers(HttpMethod.GET, "/statistic/**").authenticated());
//        return http.build();
//    }
}
