package com.houseofyameenah.config;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalModelAdvice {

    public static boolean isAdminUser(Authentication auth) {
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    @ModelAttribute("isAdmin")
    public boolean isAdmin(Authentication auth) {
        return isAdminUser(auth);
    }

    @ModelAttribute("currentUser")
    public String currentUser(Authentication auth) {
        return auth != null ? auth.getName() : "";
    }
}
