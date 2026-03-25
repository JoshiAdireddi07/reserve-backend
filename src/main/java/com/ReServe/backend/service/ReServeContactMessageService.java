package com.ReServe.backend.service;

import com.ReServe.backend.model.ContactMessage;
import com.ReServe.backend.repository.ReServeContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReServeContactMessageService {

    @Autowired
    private ReServeContactMessageRepository contactRepository;

    public ContactMessage saveMessage(ContactMessage message) {
        return contactRepository.save(message);
    }

    public List<ContactMessage> getAllMessages() {
        return contactRepository.findAll();
    }

    public ContactMessage getMessageById(Long id) {
        return contactRepository.findById(id).orElse(null);
    }

    public void deleteMessage(Long id) {
        contactRepository.deleteById(id);
    }
}
