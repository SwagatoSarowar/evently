package com.swagato.evently.services;

import com.swagato.evently.dtos.SignupRequest;
import com.swagato.evently.entities.User;
import com.swagato.evently.exceptions.EmailAlreadyInUseException;
import com.swagato.evently.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void signup(SignupRequest signupRequest) {
        String normalizedEmail = signupRequest.getEmail().trim().toLowerCase();

        boolean userExists = userRepository.existsByEmail(normalizedEmail);

        if (userExists) {
            throw new EmailAlreadyInUseException();
        }

        var hashedPassword = passwordEncoder.encode(
                signupRequest.getPassword());

        User newUser = User.builder()
                           .email(signupRequest.getEmail())
                           .firstName(signupRequest.getFirstName())
                           .password(hashedPassword)
                           .build();

        userRepository.save(newUser);
    }

}
