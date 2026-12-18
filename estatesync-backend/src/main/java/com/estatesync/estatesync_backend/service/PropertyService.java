package com.estatesync.estatesync_backend.service;



import org.springframework.stereotype.Service;

import com.estatesync.estatesync_backend.entity.Property;
import com.estatesync.estatesync_backend.repository.PropertyRepository;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public Property addProperty(Property property) {
        return propertyRepository.save(property);
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id).orElse(null);
    }

    public Property updateProperty(Long id, Property updated) {
        Property existing = propertyRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setTitle(updated.getTitle());
        existing.setCity(updated.getCity());
        existing.setType(updated.getType());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setStatus(updated.getStatus());
        return propertyRepository.save(existing);
    }

    public void deleteProperty(Long id) {
        propertyRepository.deleteById(id);
    }
}