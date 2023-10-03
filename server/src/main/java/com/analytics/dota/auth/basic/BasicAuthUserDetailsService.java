package com.analytics.dota.auth.basic;

import com.analytics.dota.auth.user.BasicUserConfiguration;
import com.analytics.dota.db.model.auth.User;
import com.analytics.dota.service.auth.UserService;
import com.analytics.dota.utils.NotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class BasicAuthUserDetailsService implements UserDetailsService {

    private final UserService userService;
    private final UserDetailsService defaultUsers;

    public BasicAuthUserDetailsService(BasicUserConfiguration basicUserConfiguration, UserService userService,
                                       PasswordEncoder passwordEncoder) {
        this.userService = userService;
        if (Objects.nonNull(basicUserConfiguration.getUsers())) {
            List<UserDetails> users = basicUserConfiguration.getUsers().stream()
                    .map(data -> org.springframework.security.core.userdetails.User.builder()
                            .username(data.username())
                            .password(passwordEncoder.encode(data.password()))
                            .roles(data.role())
                            .build())
                    .toList();
            this.defaultUsers = new InMemoryUserDetailsManager(users);
        } else this.defaultUsers = new InMemoryUserDetailsManager(Collections.emptyList());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try {
            User foundedUser = userService.getByUsername(username);
            return org.springframework.security.core.userdetails.User.builder()
                    .username(foundedUser.getUsername())
                    .password(foundedUser.getPassword())
                    .roles(foundedUser.getRole().name())
                    .build();
        } catch (NotFoundException ex) {
            return defaultUsers.loadUserByUsername(username);
        }
    }
}
