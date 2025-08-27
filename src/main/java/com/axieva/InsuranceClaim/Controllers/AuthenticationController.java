package com.axieva.InsuranceClaim.Controllers;

import com.axieva.InsuranceClaim.Entity.User;
import com.axieva.InsuranceClaim.Dtos.LoginResponse;
import com.axieva.InsuranceClaim.Dtos.UserLogin;
import com.axieva.InsuranceClaim.Dtos.UserSignup;
import com.axieva.InsuranceClaim.security.JwtUtil;
import com.axieva.InsuranceClaim.Service.AuthenticationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/auth")
@RestController
@Tag(name = "Authorization", description = "For authentication user")
public class AuthenticationController {

    private final JwtUtil jwtUtil;

    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtUtil jwtUtil, AuthenticationService authenticationService) {
        this.jwtUtil = jwtUtil;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register User")
    public ResponseEntity<User> register(@RequestBody UserSignup registerUserDto) {
        User registeredUser = authenticationService.signup(registerUserDto);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    @Operation(summary = "Login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody UserLogin loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtUtil.generateToken(authenticatedUser.getEmail(), authenticatedUser.getRole().name());

        LoginResponse loginResponse = new LoginResponse(jwtToken, jwtUtil.getJwtExpiration());

        return ResponseEntity.ok(loginResponse);
    }
}
