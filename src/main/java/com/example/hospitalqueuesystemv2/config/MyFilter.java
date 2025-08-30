package com.example.hospitalqueuesystemv2.config;

import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.service.impl.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class MyFilter extends OncePerRequestFilter {
    @Autowired
    @Lazy
    UserDetailsService userDetailsService;
    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization = request.getHeader("authorization");
        System.out.println("authorization  "+authorization);
        if (authorization == null) {
            filterChain.doFilter(request,response);
            return;
        }

        if (authorization.startsWith("Bearer ")) {
            authorization = authorization.substring(7);
            if (!jwtService.isValid(authorization)){
                doFilter(request,response,filterChain);
                return;
            }
            String email = jwtService.getEmailFromToken(authorization);
            System.out.println(email);
            User user = (User) userDetailsService.loadUserByUsername(email);
            setUserToContextHolder(user);
        }
        if (authorization.startsWith("Basic ")){
            authorization = authorization.substring(6);
            //......
        }



        filterChain.doFilter(request,response);

    }
    public void setUserToContextHolder(User user){
        var principal = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(principal);
    }
}