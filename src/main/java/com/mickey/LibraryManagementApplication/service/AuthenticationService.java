package com.mickey.LibraryManagementApplication.service;


import com.mickey.LibraryManagementApplication.dto.LoginRequestDTO;
import com.mickey.LibraryManagementApplication.dto.LoginResponseDTO;
import com.mickey.LibraryManagementApplication.dto.RegisterRequestDTO;
import com.mickey.LibraryManagementApplication.entity.Role;
import com.mickey.LibraryManagementApplication.entity.User;
import com.mickey.LibraryManagementApplication.jwt.JWTService;
import com.mickey.LibraryManagementApplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    private User checkUserExists(RegisterRequestDTO registerRequestDTO) {
        if(userRepository.existsByUsername(registerRequestDTO.username())) throw new RuntimeException("Username is already in registered");
        User user = new User();
        user.setEmail(registerRequestDTO.email().trim());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.password().trim()));
        user.setUsername(registerRequestDTO.username().trim());
        return user;
    }

    public User registerNormalUser(RegisterRequestDTO registerRequestDTO) {
        User user = checkUserExists(registerRequestDTO);
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    public User registerAdminUser(RegisterRequestDTO registerRequestDTO) {
        User user = checkUserExists(registerRequestDTO);
        user.setRole(Role.ADMIN);
        return userRepository.save(user);
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.username().trim(), loginRequestDTO.password().trim()));
        User user = userRepository.findByUsername(loginRequestDTO.username().trim()).orElseThrow(() -> new RuntimeException("User not found"));
        String token = jwtService.generateToken(user);
        return new LoginResponseDTO(token, user.getUsername(), user.getRole());
    }
}
