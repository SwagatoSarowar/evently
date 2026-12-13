package com.swagato.evently.configs;

import com.swagato.evently.entities.Role;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.FlashMapManager;
import org.springframework.web.servlet.support.SessionFlashMapManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {
        FlashMapManager flashMapManager = new SessionFlashMapManager();

        http.authorizeHttpRequests(
                    auth -> auth
                            .requestMatchers("/")
                            .permitAll()
                            .requestMatchers(
                                    "/tailwind.css", "/assets/**", "/css/**",
                                    "/js/**"
                            )
                            .permitAll()
                            .requestMatchers("/error")
                            .permitAll()
                            .requestMatchers("/auth/signup", "/auth/signin")
                            .permitAll()
                            .requestMatchers("/events")
                            .permitAll()
                            .requestMatchers("/admin/**")
                            .hasRole(Role.ADMIN.name())
                            .anyRequest()
                            .authenticated()
            )
            .formLogin(
                    form -> form
                            .loginPage("/auth/signin")
                            .usernameParameter("email")
                            .successHandler(
                                    (request, response, authentication) -> {
                                        FlashMap flashMap = new FlashMap();
                                        flashMap.put(
                                                "toastMessage",
                                                "You have successfully singed in!"
                                        );
                                        flashMap.put("toastType", "success");
                                        flashMapManager.saveOutputFlashMap(
                                                flashMap, request, response);

                                        response.sendRedirect("/");
                                    })
                            .failureHandler(
                                    (request, response, exception) -> {
                                        FlashMap flashMap = new FlashMap();
                                        flashMap.put(
                                                "toastMessage",
                                                "Invalid email or password!"
                                        );
                                        flashMap.put("toastType", "error");
                                        flashMapManager.saveOutputFlashMap(
                                                flashMap, request, response);

                                        response.sendRedirect("/auth/signin");
                                    }
                            )
                            .permitAll()
            )
            .logout(
                    logout -> logout
                            .logoutUrl("/auth/signout")
                            .logoutSuccessHandler(
                                    (request, response, authentication) -> {
                                        FlashMap flashMap = new FlashMap();
                                        flashMap.put(
                                                "toastMessage",
                                                "Successfully logged out!"
                                        );
                                        flashMap.put("toastType", "success");
                                        flashMapManager.saveOutputFlashMap(
                                                flashMap, request, response);

                                        response.sendRedirect("/");
                                    }
                            )
                            .permitAll()
            );

        return http.build();
    }
}
