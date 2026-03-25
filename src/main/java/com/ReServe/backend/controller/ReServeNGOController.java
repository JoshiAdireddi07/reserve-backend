package com.ReServe.backend.controller;

import com.ReServe.backend.model.NGODetails;
import com.ReServe.backend.service.ReServeNGOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ngos")
@CrossOrigin(origins = "*")
public class ReServeNGOController {

    @Autowired
    private ReServeNGOService ngoService;

    @PostMapping
    public NGODetails createNGO(@RequestBody NGODetails ngo) {
        return ngoService.saveNGO(ngo);
    }

    @GetMapping
    public List<NGODetails> getAllNGOs() {
        return ngoService.getAllNGOs();
    }

    @GetMapping("/{id}")
    public NGODetails getNGOById(@PathVariable Long id) {
        return ngoService.getNGOById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNGO(@PathVariable Long id) {
        ngoService.deleteNGO(id);
        return "NGO deleted successfully!";
    }
}
