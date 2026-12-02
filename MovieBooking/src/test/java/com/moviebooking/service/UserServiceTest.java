package com.moviebooking.service;

import com.moviebooking.dto.RegisterRequest;
import com.moviebooking.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UserServiceTest {
    @Test
    void registerRejectsDuplicateEmail() {
        var repository = mock(UserRepository.class);
        var encoder = new BCryptPasswordEncoder();
        when(repository.existsByEmailIgnoreCase("test@example.com")).thenReturn(true);

        var service = new UserService(repository, encoder);
        var request = new RegisterRequest("Test User", " TEST@Example.com ", "password123", "1234567890");

        var error = assertThrows(ResponseStatusException.class, () -> service.register(request));
        assertEquals(409, error.getStatusCode().value());
    }
}
