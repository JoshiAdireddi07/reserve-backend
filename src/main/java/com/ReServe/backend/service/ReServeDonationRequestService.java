package com.ReServe.backend.service;

import com.ReServe.backend.model.DonationRequest;
import com.ReServe.backend.repository.ReServeDonationRequestRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReServeDonationRequestService {

    private final ReServeDonationRequestRepository requestRepository;

    public ReServeDonationRequestService(ReServeDonationRequestRepository requestRepository) {
        this.requestRepository = requestRepository;
    }

    public List<DonationRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public DonationRequest saveRequest(DonationRequest request) {
        return requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }
}
