package com.example.schedule.service;

import com.example.schedule.entity.User;
import com.example.schedule.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;

public class UserServiceTest {

    @Test
    void findByEmail_NotFound() {
        UserRepository repo = Mockito.mock(UserRepository.class);
        Mockito.when(repo.findByEmail(anyString())).thenReturn(Optional.empty());
        UserService svc = new UserService(repo);
        assertThrows(ResponseStatusException.class, () -> svc.findByEmail("nope@test.com"));
    }
}
