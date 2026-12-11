package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserLoginRequest;
import com.project.TaskManager.application.dto.response.AuthResponse;
import com.project.TaskManager.application.exception.UserNotFoundException;
import com.project.TaskManager.application.service.AuthService;
import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.repository.UserRepository;
import com.project.TaskManager.infrastructure.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Override
    public AuthResponse login(UserLoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!user.getIsActive()) {
            throw new RuntimeException("User account is inactive");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtProvider.generateToken(user.getUsername(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .build();
    }




    @Override
    public AuthResponse register(UserCreateRequest request) {
        // Kullanıcı adı kontrolü
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Bu kullanıcı adı zaten alınmış!");
        }

        Role assignedRole = Role.ROLE_USER; // Herkes ilk başta kesinlikle USER başlar
        boolean isPending = false;

        // Eğer gelen istekte ADMIN rolü talep edilmişse onay sürecini başlat
        if (request.getRole() == Role.ROLE_ADMIN) {
            isPending = true;
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(assignedRole) // Veritabanına USER olarak yazılıyor
                .adminApprovalPending(isPending) // ADMIN talep ettiyse TRUE, etmediyse FALSE
                .isActive(true) // Yeni kayıtların hesabı varsayılan olarak aktif olsun
                .build();

        userRepository.save(user);


        // Kullanıcı kaydedildikten sonra ona özel token üretiliyor (Hata buradaydı, parametre eklendi)
        String token = jwtProvider.generateToken(user.getUsername(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                // .token(jwtProvider.generateToken(user.getUsername()))
                .build();
    }
}


