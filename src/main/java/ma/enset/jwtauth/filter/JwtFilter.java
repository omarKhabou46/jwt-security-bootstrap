package ma.enset.jwtauth.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.enset.jwtauth.service.CustomizeUsersDetailsService;
import ma.enset.jwtauth.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private JwtUtils jwtUtils;
    private CustomizeUsersDetailsService customizeUsersDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authorization = request.getHeader("Authorization");
        String token = null;
        String userName = null;

        // 1. Extraction sécurisée
        if (authorization != null && authorization.startsWith("Bearer ")) {
            token = authorization.substring(7);
            // Ajoute un try-catch ici si ton extractUserName peut lever une ExpiredJwtException
            userName = jwtUtils.extractUserName(token);
        }

        // 2. Vérification du contexte
        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = customizeUsersDetailsService.loadUserByUsername(userName);

            if (jwtUtils.validateToken(userDetails, token)) {
                // OPTIMISATION : On passe 'userDetails' au lieu de 'userDetails.getUsername()'
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // Lie les détails de la requête HTTP (IP, Session ID) à l'objet d'authentification
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }

        // 3. TOUJOURS continuer la chaîne (C'est bon, tu l'as mis !)
        filterChain.doFilter(request, response);
    }

    @Autowired
    public void setJwtUtils(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Autowired
    public void setCustomizeUsersDetailsService(CustomizeUsersDetailsService customizeUsersDetailsService) {
        this.customizeUsersDetailsService = customizeUsersDetailsService;
    }
}
