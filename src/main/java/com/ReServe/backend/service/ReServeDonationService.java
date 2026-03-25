package com.ReServe.backend.service;

import com.ReServe.backend.model.Donation;
import com.ReServe.backend.repository.ReServeDonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReServeDonationService {

    @Autowired
    private ReServeDonationRepository donationRepository;

    // Save a new donation
    public Donation saveDonation(Donation donation) {
        return donationRepository.save(donation);
    }

    // Get all donations
    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    // Get donation by ID
    public Donation getDonationById(Long id) {
        Optional<Donation> donation = donationRepository.findById(id);
        return donation.orElse(null);
    }

    // Delete donation by ID
    public void deleteDonation(Long id) {
        donationRepository.deleteById(id);
    }
}
