package com.ReServe.backend.service;

import com.ReServe.backend.model.NGODetails;
import com.ReServe.backend.repository.ReServeNGODetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReServeNGOService {

    @Autowired
    private ReServeNGODetailsRepository ngoRepository;

    public NGODetails saveNGO(NGODetails ngo) {
        return ngoRepository.save(ngo);
    }

    public List<NGODetails> getAllNGOs() {
        return ngoRepository.findAll();
    }

    public NGODetails getNGOById(Long id) {
        return ngoRepository.findById(id).orElse(null);
    }

    public void deleteNGO(Long id) {
        ngoRepository.deleteById(id);
    }
}
