package com.codingshuttle.spring_boot_practice.spring_security.config;

import com.codingshuttle.spring_boot_practice.excercises.module5.filters.LoggingFilter;
import com.codingshuttle.spring_boot_practice.spring_security.enums.Permission;
import com.codingshuttle.spring_boot_practice.spring_security.enums.Role;
import com.codingshuttle.spring_boot_practice.spring_security.filters.JwtAuthFilter;
import com.codingshuttle.spring_boot_practice.spring_security.handler.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.bytebuddy.utility.nullability.MaybeNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.ArrayList;
import java.util.List;

import static com.codingshuttle.spring_boot_practice.spring_security.enums.Permission.*;
import static com.codingshuttle.spring_boot_practice.spring_security.enums.Role.*;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@Slf4j
public class WebSecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final LoggingFilter loggingFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final String[] PUBLIC_ROUTES = {
            "/auth/**", "/user/**", "/home.html", "/error"
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

        httpSecurity
                .authorizeHttpRequests(authConfig -> authConfig
                        .requestMatchers(PUBLIC_ROUTES).permitAll()
                        .requestMatchers(HttpMethod.GET, "/posts/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/posts/**").hasAnyRole(
                                ADMIN.name(), CREATOR.name())
                        .requestMatchers(HttpMethod.GET, "/posts/**")
                            .hasAnyAuthority(POST_VIEW.name(), USER_VIEW.name())
                        .requestMatchers(HttpMethod.POST, "/posts/**")
                            .hasAnyAuthority(POST_CREATE.name(), USER_CREATE.name())
                        .requestMatchers(HttpMethod.PUT, "/posts/**")
                            .hasAnyAuthority(POST_UPDATE.name(), USER_UPDATE.name())
                        .requestMatchers(HttpMethod.DELETE, "/posts/**")
                            .hasAnyAuthority(POST_DELETE.name(), USER_DELETE.name())
                        .anyRequest().authenticated())
                .csrf(csrfConfig -> csrfConfig.disable())
                .sessionManagement(sessionManagementConfig ->
                        sessionManagementConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(loggingFilter, JwtAuthFilter.class)
                .oauth2Login(oauth2Config -> oauth2Config
                        .failureHandler((request, response, exception) -> {

                            log.error("OAuth2 Login Failed: ", exception);

                            response.sendRedirect("/login?error=true");
                        })
                        .successHandler(oAuth2SuccessHandler)
                );
        /*.formLogin(Customizer.withDefaults());*/

        return httpSecurity.build();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config){
        return config.getAuthenticationManager();
    }

    /*@Bean
    UserDetailsService userDetailsService(){
        UserDetails normalUser = User
                .withUsername("sai")
                .password(passwordEncoder().encode("password"))
                .roles("USER")
                .build();

        UserDetails adminUser = User
                .withUsername("admin")
                .password(passwordEncoder().encode("password"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(normalUser, adminUser);
    }*/
}
