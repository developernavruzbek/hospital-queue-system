package com.example.hospitalqueuesystemv2.config;

import com.example.hospitalqueuesystemv2.entity.User;
import com.example.hospitalqueuesystemv2.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.web.servlet.filter.OrderedFormContentFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.Optional;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
@EnableJpaAuditing
public class SecurityConf {

    final UserRepository userRepository;
    final MyFilter myFilter;

    @Bean
    public AuditorAware<Long> auditorAware() {
        return () -> {
            User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            return Optional.ofNullable(user.getId());
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, OrderedFormContentFilter formContentFilter) throws Exception {
        return http
                .csrf(c -> c.disable())
                .cors(c -> c.disable())
                .authorizeHttpRequests(auth ->
                        auth
                                .requestMatchers("/auth/**",
                                        "/swagger-ui/**",
                                        "/v3/**",
                                        "/webjars/**",
                                        "/swagger-ui.html"
                                ).permitAll()
                                .requestMatchers("/info/events","/info/updates")
                                .hasRole("ADMIN")
                                .anyRequest()
                                .authenticated()// Allow access to info endpoints
                )
                .addFilterBefore(myFilter, UsernamePasswordAuthenticationFilter.class)
                .userDetailsService(userDetailsService())
                .build();
    }
    @Bean
    public UserDetailsService userDetailsService(){
        return (username)-> userRepository.findByEmail(username).orElseThrow();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}