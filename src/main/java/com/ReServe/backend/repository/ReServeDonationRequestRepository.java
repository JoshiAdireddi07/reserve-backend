package com.ReServe.backend.repository;

import com.ReServe.backend.model.DonationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReServeDonationRequestRepository extends JpaRepository<DonationRequest, Long> {
}
