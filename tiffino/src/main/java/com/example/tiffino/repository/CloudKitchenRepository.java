package com.example.tiffino.repository;

import com.example.tiffino.entity.CloudKitchen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CloudKitchenRepository extends JpaRepository<CloudKitchen, String> {
    // This query finds the last kitchen ID for a given city-division prefix
    // For example, it will find "PUNKAT002" if "PUNKAT001" already exists.
    Optional<CloudKitchen> findTopByCloudKitchenIdStartingWithOrderByCloudKitchenIdDesc(String prefix);
}