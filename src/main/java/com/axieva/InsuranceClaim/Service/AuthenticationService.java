package com.axieva.InsuranceClaim.Service;

import com.axieva.InsuranceClaim.Entity.User;
import com.axieva.InsuranceClaim.Repositories.UserRepo;
import com.axieva.InsuranceClaim.Dtos.UserLogin;
import com.axieva.InsuranceClaim.Dtos.UserSignup;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuthenticationService {

    private final UserRepo userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepo userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User signup(UserSignup input) {
        User user = new User(input.getName(), input.getEmail(), passwordEncoder.encode(input.getPassword()), input.getRole());
        return userRepository.save(user);
    }

    public User authenticate(UserLogin input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );
        log.info("User Authenticated.");
        return userRepository.findByEmail(input.getEmail());
    }
}