package com.project.TaskManager.infrastructure.security;

import com.project.TaskManager.application.exception.UserNotFoundException;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;



import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import java.util.Collections;

@Configuration
@RequiredArgsConstructor

@EnableMethodSecurity
public class SecurityConfig {

    private final UserRepository userRepository;

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new UserNotFoundException("User not found"));

            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    user.getIsActive(),          // enabled
                    true,                        // accountNonExpired
                    true,                        // credentialsNonExpired
                    true,                        // accountNonLocked
                   // Collections.singleton(new SimpleGrantedAuthority(user.getRole().name()))
                   // Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))  ROLE Ön Ek eklemsi yüzünden rol uyumsuzluğu  403 Forbidden Error !!!!!!!!!
                    Collections.singleton(new SimpleGrantedAuthority(user.getRole().name()))

            );
        };
    }

    @Bean
    public AuthenticationProvider authenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}