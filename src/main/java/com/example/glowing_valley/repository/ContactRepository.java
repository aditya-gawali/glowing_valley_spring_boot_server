package com.example.glowing_valley.repository;

import com.example.glowing_valley.document.Contact;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ContactRepository extends MongoRepository<Contact, String> {
}
