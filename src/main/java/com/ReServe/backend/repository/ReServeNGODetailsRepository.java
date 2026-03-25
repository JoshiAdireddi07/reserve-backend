package com.ReServe.backend.repository;

import com.ReServe.backend.model.NGODetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReServeNGODetailsRepository extends JpaRepository<NGODetails, Long> {
}
