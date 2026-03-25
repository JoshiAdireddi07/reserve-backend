package com.ReServe.backend.repository;

import com.ReServe.backend.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReServeContactMessageRepository extends JpaRepository<ContactMessage, Long> {
}
