package com.ReServe.backend.config;

import com.ReServe.backend.model.User;
import com.ReServe.backend.model.Donation;
import com.ReServe.backend.repository.UserRepository;
import com.ReServe.backend.repository.ReServeDonationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ReServeDonationRepository reServeDonationRepository;

    public DataLoader(UserRepository userRepository, ReServeDonationRepository reServeDonationRepository) {
        this.userRepository = userRepository;
        this.reServeDonationRepository = reServeDonationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // ✅ Check if database already has data
        if (userRepository.count() == 0) {
            User user1 = new User(null, "John Doe", "john@example.com", "password123", "USER", null, null, true);
            User user2 = new User(null, "Admin User", "admin@example.com", "adminpass", "ADMIN", null, null, true);

            userRepository.save(user1);
            userRepository.save(user2);

            System.out.println("✅ Sample users added!");
        }

        if (reServeDonationRepository.count() == 0) {
            Donation donation1 = new Donation();
            donation1.setDescription("Clothes Donation");
            donation1.setQuantity(50);
            donation1.setLocation("Hyderabad");
            donation1.setDonor(userRepository.findByEmail("john@example.com").orElse(null));

            reServeDonationRepository.save(donation1);

            System.out.println("✅ Sample donation added!");
        }
    }
}
