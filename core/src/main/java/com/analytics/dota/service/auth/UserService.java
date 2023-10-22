package com.analytics.dota.service.auth;

import com.analytics.dota.db.dao.auth.UserRepository;
import com.analytics.dota.db.model.auth.User;
import com.analytics.dota.mapper.updater.ModelUpdater;
import com.analytics.dota.service.BaseEntityService;
import com.analytics.dota.utils.NotFoundException;
import com.analytics.dota.utils.ValidationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class UserService extends BaseEntityService {

    private final UserRepository repository;
    private final ModelUpdater updater;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, ModelUpdater updater) {
        this.repository = repository;
        this.updater = updater;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Transactional
    public User create(@NotNull User data) {
        if (isUserExistByUsername(data.getUsername())) {
            throw new ValidationException("Can't create user cause user with username " + data.getUsername() + " already exist");
        }
        if (isUserExistByEmail(data.getEmail())) {
            throw new ValidationException("Can't create user cause user with email " + data.getEmail() + " already exist");
        }
        String encodePassword = passwordEncoder.encode(data.getPassword());
        data.setPassword(encodePassword);
        data.setCreateDate(LocalDateTime.now());
        data.setModifDate(LocalDateTime.now());
        log.debug("UserService::create {}", data);
        return repository.saveAndFlush(data);
    }

    @Transactional
    public User update(@NotNull User data) {
        User founded = repository.getReferenceById(data.getId());
        String oldPassword = founded.getPassword();
        updater.user(founded, data);
        founded.setPassword(oldPassword);
        log.debug("UserService::update {}", data);
        return repository.saveAndFlush(founded);
    }

    @Transactional
    public User changePassword(@NotBlank String id, @NotBlank String oldPassword, @NotBlank String newPassword) {
        User founded = getById(id);
        if (!passwordEncoder.matches(oldPassword, founded.getPassword())) {
            throw new ValidationException("Old password doesn't match for user id " + id);
        }
        String encodeNewPassword = passwordEncoder.encode(newPassword);
        founded.setPassword(encodeNewPassword);
        log.debug("UserService::changePassword for user id {}", id);
        return repository.saveAndFlush(founded);
    }

    public User getById(@NotBlank String id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Not found user by id = " + id));
    }

    public User getByUsername(@NotBlank String username) {
        return repository.findByUsername(username).orElseThrow(() -> new NotFoundException("Not found user by username = " + username));
    }

    public User getByEmail(@NotBlank String email) {
        return repository.findByEmail(email).orElseThrow(() -> new NotFoundException("Not found user by email = " + email));
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public boolean isUserExistByUsername(@NotBlank String username) {
        return repository.existsUserByUsername(username);
    }

    public boolean isUserExistByEmail(@NotBlank String email) {
        return repository.existsUserByEmail(email);
    }

    public void remove(@NotBlank String id) {
        repository.deleteById(id);
    }
}
