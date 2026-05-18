package jp.co.developersb.config.chapter7_config;

import jp.co.developersb.service.chapter7_service.AppUserDetailsService7;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
public class SecurityConfig7 {

    @Bean
    @Order(1)
    SecurityFilterChain chapter7SecurityFilterChain(
            HttpSecurity http,
            DaoAuthenticationProvider chapter7AuthenticationProvider
    ) throws Exception {
        http
                .securityMatcher("/api/**")
                .authenticationProvider(chapter7AuthenticationProvider)
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(
                                "/api/product-list",
                                "/api/product-management",
                                "/api/product-management/**",
                                "/api/product-registration",
                                "/api/login",
                                "/api/logout"
                        )
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/api/product-list").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/auth/status").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/product-management").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/product-registration").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/product-management/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/logout").authenticated()
                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginProcessingUrl("/api/login")
                        .successHandler((request, response, authentication) -> {
                            response.setStatus(HttpStatus.OK.value());
                            response.setContentType("application/json");
                            response.getWriter().write("{\"authenticated\":true}");
                        })
                        .failureHandler((request, response, exception) -> {
                            response.sendError(HttpStatus.UNAUTHORIZED.value());
                        })
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/api/logout")
                        .logoutSuccessHandler((request, response, authentication) -> {
                            response.setStatus(HttpStatus.NO_CONTENT.value());
                        })
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
                );

        return http.build();
    }

    @Bean
    DaoAuthenticationProvider chapter7AuthenticationProvider(
            AppUserDetailsService7 userDetailsService,
            PasswordEncoder passwordEncoder
    ) {
        var provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
}
