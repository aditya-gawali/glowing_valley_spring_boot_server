package com.example.glowing_valley.service;

import com.example.glowing_valley.dto.request.ContactRequest;
import com.example.glowing_valley.dto.request.ProductRequest;
import com.example.glowing_valley.dto.response.ContactResponse;
import com.example.glowing_valley.dto.response.ProductResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ContactService {

    ContactResponse addContact(ContactRequest request);

    ContactResponse getContactById(String id);

    List<ContactResponse> getAllContacts();

    ContactResponse updateContact(String id, ContactRequest request);

    ContactResponse deleteContact(String id);
}
