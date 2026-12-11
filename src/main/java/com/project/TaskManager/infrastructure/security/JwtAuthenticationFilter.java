package com.project.TaskManager.infrastructure.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import jakarta.annotation.Nonnull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

/*
        private final JwtProvider jwtProvider;
        private final UserDetailsService userDetailsService;

        @Override
        protected void doFilterInternal(
                @Nonnull HttpServletRequest request,
                @Nonnull HttpServletResponse response,
                @Nonnull FilterChain filterChain
        ) throws ServletException, IOException {
            final String authHeader = request.getHeader("Authorization");

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
                return;
            }

            try {
                final String jwt = authHeader.substring(7);
                final String username = jwtProvider.extractUsername(jwt);

                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

                    if (jwtProvider.isTokenValid(jwt, userDetails)) {
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities()
                                );
                        authToken.setDetails(
                                new WebAuthenticationDetailsSource().buildDetails(request)
                        );
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                }
            } catch (Exception ex) {
                SecurityContextHolder.clearContext();
            }

            filterChain.doFilter(request, response);
        }
    }

 */
// 11/12/2026 yeniden düzenlendi expired token clearing




   //  çalışan eski
    private final JwtProvider jwtProvider;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @Nonnull HttpServletRequest request,   // gelen HTTP isteği
            @Nonnull HttpServletResponse response,  // client a gönderilecek cevap
            @Nonnull FilterChain filterChain // filtre zinciri,  sonraki filtreye geçer
    ) throws ServletException, IOException { // her http isteğinde 1 kere çalışır, Controllerdan önce çalışır, güvenlik kontrolu yapar
        final String authHeader = request.getHeader("Authorization");  // HTTP header dan Authorization alınır
        final String jwt;
        final String username;

        if (authHeader == null || !authHeader.startsWith("Bearer ")) { // eğer Authorization Header ypksa veya Bearer ile başlamıyorsa token yok kabul edilir
            filterChain.doFilter(request, response); // sonraki filtreye geçer
            return;
        }

        jwt = authHeader.substring(7);  // bearer kısmı silinir 7 karakter 6 harf + 1 adet space
        username = jwtProvider.extractUsername(jwt);  // JWT decode edilir. İçindeki username alınır

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {  // kullanıcı daha önce authenticate edilmiş mi
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username); // user db den çekilir. şifre, roller,yetkiler çekilir

            if (jwtProvider.isTokenValid(jwt, userDetails)) {   // token validate etme
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken( // bu kullanıcı doğrulandığında çalışır
                        userDetails,
                        null, // tekrar şifreye gerek yok doğrulandı
                        userDetails.getAuthorities() // roller admin user vs
                );
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)  //isteğin detayları eklenir ip adr session bilgisi
                );
                SecurityContextHolder.getContext().setAuthentication(authToken); // kullanıcıyı sisteme login etme başarılıysa içine login konulur,
                // spring artık kullanıcıyı authenticated sayar
            }
        }
        filterChain.doFilter(request, response);  // request artık controller a gider
    }
}





//  OncePerRequestFilter  her istekte 1 kere  çalışır

//  SecurityContextHolder  login olmuş kullanıcıyı tutar

//  UserDetailsService   kullanıcıyı DB den yükler

//  UsernamePasswordAuthenticationToken   Authenticate olmuş kullanıcı nesnesi

//  FilterChain   sonraki filtreye geçiş

/* Burası Controller dan da önce çalışır */



/*
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import jakarta.annotation.Nonnull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @Nonnull HttpServletRequest request,   // gelen HTTP isteği
            @Nonnull HttpServletResponse response,  // client a gönderilecek cevap
            @Nonnull FilterChain filterChain // filtre zinciri,  sonraki filtreye geçer
    ) throws ServletException, IOException { // her http isteğinde 1 kere çalışır, Controllerdan önce çalışır, güvenlik kontrolu yapar
        final String authHeader = request.getHeader("Authorization"); // HTTP header dan Authorization alınır
        final String jwt;
        final String username;

        if (authHeader == null || !authHeader.startsWith("Bearer ")) { // eğer Authorization Header ypksa veya Bearer ile başlamıyorsa token yok kabul edilir
            filterChain.doFilter(request, response); // sonrakı filtreye geçer
            return;
        }

        jwt = authHeader.substring(7); // bearer kısmı silinir 7 karakter 6 harf + 1 adet space
        username = jwtProvider.extractUsername(jwt); // JWT decode edilir. İçindeki username alınır

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) { // kullanıcı daha önce authenticate edilmiş mi
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

            if (jwtProvider.isTokenValid(jwt, userDetails)) { // token validate etme
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(  // bu kullanıcı doğrulandığında çalışır
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
*/