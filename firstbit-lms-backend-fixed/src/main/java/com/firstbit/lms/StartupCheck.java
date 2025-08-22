package com.firstbit.lms;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.firstbit.lms.user.UserRepository;

@Component
public class StartupCheck implements CommandLineRunner {

    private final UserRepository users;

    public StartupCheck(UserRepository users) {
        this.users = users;
    }

    @Override
    public void run(String... args) {
        try {
            long count = users.count();
            System.out.println("✅ StartupCheck: User table accessible, total users = " + count);
        } catch (Exception e) {
            System.err.println("❌ StartupCheck failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
