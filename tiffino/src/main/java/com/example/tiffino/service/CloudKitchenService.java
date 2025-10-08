package com.example.tiffino.service;

import com.example.tiffino.entity.CloudKitchen;
import com.example.tiffino.repository.CloudKitchenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CloudKitchenService {

    @Autowired
    private CloudKitchenRepository cloudKitchenRepository;

    public CloudKitchen createCloudKitchen(CloudKitchen cloudKitchen) {
        String generatedId = generateCloudKitchenId(cloudKitchen.getCity(), cloudKitchen.getDivision());
        cloudKitchen.setCloudKitchenId(generatedId);
        return cloudKitchenRepository.save(cloudKitchen);
    }

    private String generateCloudKitchenId(String city, String division) {
        // Create prefix: PUNE + KATRAJ -> PUNKAT
        String cityPrefix = city.substring(0, Math.min(city.length(), 3)).toUpperCase();
        String divisionPrefix = division.substring(0, Math.min(division.length(), 3)).toUpperCase();
        String prefix = cityPrefix + divisionPrefix;

        // Find the last ID with this prefix, e.g., PUNKAT001
        Optional<CloudKitchen> lastKitchen = cloudKitchenRepository.findTopByCloudKitchenIdStartingWithOrderByCloudKitchenIdDesc(prefix);

        int newNumber = 1;
        if (lastKitchen.isPresent()) {
            String lastId = lastKitchen.get().getCloudKitchenId();
            // Extract number from the end of the ID string
            int lastNumber = Integer.parseInt(lastId.substring(prefix.length()));
            newNumber = lastNumber + 1;
        }

        // Format number to 3 digits (e.g., 1 -> 001, 12 -> 012)
        return prefix + String.format("%03d", newNumber);
    }
}