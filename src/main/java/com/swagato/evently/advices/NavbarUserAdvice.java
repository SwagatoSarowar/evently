package com.swagato.evently.advices;

import com.swagato.evently.dtos.NavbarUserDto;
import com.swagato.evently.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@AllArgsConstructor
public class NavbarUserAdvice {

    private final UserRepository userRepository;

    @ModelAttribute("currentUser")
    public NavbarUserDto currentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return null;
        }

        return userRepository.findByEmail(authentication.getName())
                             .map(user -> new NavbarUserDto(
                                     user.getFullName(),
                                     user.getEmail(),
                                     (user.getImageUrl() != null && !user.getImageUrl()
                                                                         .isBlank())
                                             ? user.getImageUrl()
                                             : "https://ui-avatars.com/api/?name=" + user.getFirstName() + "&length=1&background=27272a&color=ffffff&bold=true"
                             ))
                             .orElse(null);
    }
}