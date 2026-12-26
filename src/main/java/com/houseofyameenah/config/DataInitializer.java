package com.houseofyameenah.config;

import com.houseofyameenah.model.AppUser;
import com.houseofyameenah.model.Role;
import com.houseofyameenah.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public DataInitializer(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @Value("${app.seed.admin-password}")
    private String adminPassword;

    @Value("${app.seed.staff-password}")
    private String staffPassword;

    @Override
    public void run(String... args) {
        if (users.count() > 0) {
            return;
        }
        users.save(newUser("admin", "Admin", Role.ADMIN, adminPassword));
        users.save(newUser("staff", "Staff Member", Role.STAFF, staffPassword));
    }

    private AppUser newUser(String username, String fullName, Role role, String rawPassword) {
        AppUser user = new AppUser();
        user.setUsername(username);
        user.setFullName(fullName);
        user.setRole(role);
        user.setPassword(encoder.encode(rawPassword));
        return user;
    }
}
