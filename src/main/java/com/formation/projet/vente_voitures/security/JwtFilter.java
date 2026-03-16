package com.formation.projet.vente_voitures.security;

import com.formation.projet.vente_voitures.enums.UtilisateurRole;
import com.formation.projet.vente_voitures.service.UserDetailsAuthService;
import com.formation.projet.vente_voitures.utils.JwtService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsAuthService userDetailsAuthService;

    public JwtFilter(JwtService jwtService, UserDetailsAuthService userDetailsAuthService) {
        this.jwtService = jwtService;
        this.userDetailsAuthService = userDetailsAuthService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        String email = jwtService.extractEmail(token);

        String utilisateurId = jwtService.extractUtilisateurId(token);

        UtilisateurRole role = jwtService.extractRole(token);

        String emailAndRole = email+":"+role;

        request.setAttribute("utilisateurId", utilisateurId); // injecter l'ID dans la requête

        UserDetails userDetails = userDetailsAuthService.loadUserByUsername(emailAndRole);

        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(auth);

        filterChain.doFilter(request, response);
    }
}