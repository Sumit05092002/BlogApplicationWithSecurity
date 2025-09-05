package com.Sumit.BlogApplicationWithSecurity.JWT;


import com.Sumit.BlogApplicationWithSecurity.Model.CustomUserDetails;
import com.Sumit.BlogApplicationWithSecurity.Model.Users;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    JWTService jService;
    @Autowired
    UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getServletPath();
        if(path.equals("/signup")||path.equals("/login")||path.equals("/verify-otp")){
            filterChain.doFilter(request,response);
            return;
        }
        String header = request.getHeader("Authorization");
        if(header==null||header.startsWith("Bearer ") == false){
            filterChain.doFilter(request,response);
            return;
        }
        //Flow: Token in req -> email extracted from token -> user loaded from the database using the email in the token->token sent for validation : Here 2 things are occuring->First token is expired or not-> second the user fetched from the db that email and email in the token are matching or not-> Token valid then user set in securityContextHolder.

        String token = header.substring(7);
        String email = jService.getEmail(token);
        if(email != null && SecurityContextHolder.getContext().getAuthentication() == null){
            CustomUserDetails customUserDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(email);
            Users user = customUserDetails.getUser();
            if(jService.validateToken(token,email,user)){
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(customUserDetails,null,customUserDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request,response);
    }
}
