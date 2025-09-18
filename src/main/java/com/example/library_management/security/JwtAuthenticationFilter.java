package com.example.library_management.security;

import java.io.IOException;
import java.util.stream.Collectors;


import java.util.List;  // ✅ correct

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.library_management.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Extract token from Authorization header
         String authHeader = request.getHeader("Authorization");
        String username = null;
        String jwtToken = null;

        // check if Authorization header is present and starts with "Bearer"
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extract jwt token from header
        jwtToken = authHeader.substring(7); // Remove "Bearer " prefix
        username = jwtService.extractUsername(jwtToken);

        // check if we have a username and no authentication exist yet
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // get the user details form database
            var userDetails = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("user not fooud"));

            // Validate the token
            if (jwtService.isTokenValid(jwtToken, userDetails)) {
                // create authentication with user role

                List<SimpleGrantedAuthority> authorities = userDetails.getRoles().stream()
                        .map(SimpleGrantedAuthority::new).collect(Collectors.toList());

                // { Create authentication token and set it in SecurityContext} from deepseek
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
                        null, authorities);

                // Set authentication details
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // update security context with authentication
                SecurityContextHolder.getContext().setAuthentication(authToken);

            }

        }
        filterChain.doFilter(request, response);
    }
}