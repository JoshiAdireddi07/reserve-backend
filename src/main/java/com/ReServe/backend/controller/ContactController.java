package com.ReServe.backend.controller;

import com.ReServe.backend.model.ContactMessage;
import com.ReServe.backend.service.ReServeContactMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ReServeContactMessageService contactService;

    // Create a new contact message
    @PostMapping
    public ContactMessage createMessage(@RequestBody ContactMessage message) {
        return contactService.saveMessage(message);
    }

    // Get all contact messages (Admin use)
    @GetMapping
    public List<ContactMessage> getAllMessages() {
        return contactService.getAllMessages();
    }

    // Get a single contact message by ID
    @GetMapping("/{id}")
    public ContactMessage getMessageById(@PathVariable Long id) {
        return contactService.getMessageById(id);
    }

    // Delete a contact message by ID
    @DeleteMapping("/{id}")
    public String deleteMessage(@PathVariable Long id) {
        contactService.deleteMessage(id);
        return "Message deleted successfully!";
    }
}
