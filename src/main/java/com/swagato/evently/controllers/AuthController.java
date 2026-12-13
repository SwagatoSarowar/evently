package com.swagato.evently.controllers;

import com.swagato.evently.dtos.SigninRequest;
import com.swagato.evently.dtos.SignupRequest;
import com.swagato.evently.exceptions.EmailAlreadyInUseException;
import com.swagato.evently.services.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@AllArgsConstructor
@Controller
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        SignupRequest signupRequest = new SignupRequest();
        model.addAttribute("signupRequest", signupRequest);

        return "auth/signup";
    }

    @PostMapping("/signup")
    public String processSignup(
            @Valid @ModelAttribute("signupRequest") SignupRequest signupRequest,
            BindingResult bindingResult
    ) {
        if (!bindingResult.hasFieldErrors("password")
                && !bindingResult.hasFieldErrors("confirmPassword")
                && signupRequest.getPassword() != null
                && !signupRequest.getPassword().equals(
                signupRequest.getConfirmPassword())) {
            bindingResult.rejectValue(
                    "confirmPassword", "password.mismatch",
                    "Passwords do not match"
            );
        }

        if (bindingResult.hasErrors()) {
            return "auth/signup";
        }

        try {
            authService.signup(signupRequest);
        } catch (EmailAlreadyInUseException e) {
            bindingResult.rejectValue(
                    "email", "email.mismatch", e.getMessage());
            return "auth/signup";
        }

        return "redirect:/";
    }

    @GetMapping("/signin")
    public String showSigninForm(Model model) {
        SigninRequest signinRequest = new SigninRequest();
        model.addAttribute("signinRequest", signinRequest);

        return "auth/signin";
    }
}
