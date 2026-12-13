
package com.eventbooking.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.mockito.ArgumentMatchers.any;

import com.eventbooking.entity.User;
import com.eventbooking.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldRegisterUserWithEncryptedPassword() {

        when(userRepository.existsByEmail("test@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encrypted-password");
        
        when(userRepository.save(any(User.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

        User user = userService.register(
                "Test User",
                "test@gmail.com",
                "password123"
        );

        assertEquals("Test User", user.getFullName());
        assertEquals("test@gmail.com", user.getEmail());
        assertEquals("encrypted-password", user.getPassword());
        assertNotEquals("password123", user.getPassword());
    }
    
    @Test
    void shouldNotRegisterUserWithExistingEmail() {

        when(userRepository.existsByEmail("test@gmail.com"))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            userService.register(
                    "Another User",
                    "test@gmail.com",
                    "password123"
            );
        });
    }
}