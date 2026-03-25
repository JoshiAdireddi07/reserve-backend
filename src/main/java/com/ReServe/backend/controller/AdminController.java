package com.ReServe.backend.controller;

import com.ReServe.backend.model.User;
import com.ReServe.backend.model.NGODetails;
import com.ReServe.backend.model.Donation;
import com.ReServe.backend.service.ReServeUserService;
import com.ReServe.backend.service.ReServeNGOService;
import com.ReServe.backend.service.ReServeDonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private ReServeUserService userService;

    @Autowired
    private ReServeNGOService ngoService;

    @Autowired
    private ReServeDonationService donationService;

    // ==========================
    // USERS
    // ==========================
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }

    // ==========================
    // NGOs
    // ==========================
    @GetMapping("/ngos")
    public List<NGODetails> getAllNGOs() {
        return ngoService.getAllNGOs();
    }

    @DeleteMapping("/ngos/{id}")
    public String deleteNGO(@PathVariable Long id) {
        ngoService.deleteNGO(id);
        return "NGO deleted successfully!";
    }

    // ==========================
    // DONATIONS
    // ==========================
    @GetMapping("/donations")
    public List<Donation> getAllDonations() {
        return donationService.getAllDonations();
    }

    @DeleteMapping("/donations/{id}")
    public String deleteDonation(@PathVariable Long id) {
        donationService.deleteDonation(id);
        return "Donation deleted successfully!";
    }
}
