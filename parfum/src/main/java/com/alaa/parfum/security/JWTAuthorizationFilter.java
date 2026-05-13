package com.alaa.parfum.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

public class JWTAuthorizationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String jwt = request.getHeader("Authorization");
        System.out.println("--- Incoming Request: " + request.getMethod() + " " + request.getRequestURI());
        System.out.println("--- Authorization Header: " + (jwt != null ? "PRESENT" : "MISSING"));

 
        // Pas de token → on laisse passer
        if (jwt == null || !jwt.startsWith(SecParams.PREFIX)) {
            filterChain.doFilter(request, response);
            return;
        }

        // Nettoyage du token : on retire tous les "Bearer " et les espaces en trop
        // Cela règle le problème si Angular envoie "Bearer Bearer ..."
        try {
            if (jwt != null && jwt.startsWith(SecParams.PREFIX)) {
                Algorithm algorithm = Algorithm.HMAC256(SecParams.SECRET);
                JWTVerifier verifier = JWT.require(algorithm).build();
                DecodedJWT decodedJWT = verifier.verify(jwt.replace(SecParams.PREFIX, "").replace("Bearer", "").trim());

                String username = decodedJWT.getSubject();
                List<String> roles = decodedJWT.getClaims().get("roles").asList(String.class);

                Collection<GrantedAuthority> authorities = new ArrayList<>();
                roles.forEach(r -> authorities.add(new SimpleGrantedAuthority(r)));

                UsernamePasswordAuthenticationToken user = new UsernamePasswordAuthenticationToken(username, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(user);
                System.out.println("Authenticated user: " + username + " with roles: " + roles);
            }
        } catch (Exception e) {
            System.out.println("JWT Verification failed but allowing request to proceed: " + e.getMessage());
        }

        filterChain.doFilter(request, response);
    }
}