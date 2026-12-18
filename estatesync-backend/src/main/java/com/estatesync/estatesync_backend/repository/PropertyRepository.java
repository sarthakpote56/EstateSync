package com.estatesync.estatesync_backend.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.estatesync.estatesync_backend.entity.Property;

public interface PropertyRepository extends JpaRepository<Property, Long> {
}
