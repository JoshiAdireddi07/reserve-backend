package com.ReServe.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ReServe.backend.model.Donation;

@Repository
public interface ReServeDonationRepository extends JpaRepository<Donation, Long> {
}