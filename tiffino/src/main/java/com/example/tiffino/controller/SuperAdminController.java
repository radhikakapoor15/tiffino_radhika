package com.example.tiffino.controller;

import com.example.tiffino.entity.CloudKitchen;
import com.example.tiffino.service.CloudKitchenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
// The URL mapping remains the same: /api/admin
@RequestMapping("/api/admin")
// Class name updated to reflect its purpose
public class SuperAdminController { // <--- CLASS NAME CHANGED

    @Autowired
    private CloudKitchenService cloudKitchenService;

    /**
     * Endpoint: POST http://localhost:3030/api/admin/cloudkitchen
     */
    @PostMapping("/cloudkitchen")
    @PreAuthorize("hasAuthority('ROLE_SUPER_ADMIN')")
    public ResponseEntity<CloudKitchen> saveCloudKitchen(@RequestBody CloudKitchen cloudKitchen) {
        CloudKitchen savedKitchen = cloudKitchenService.createCloudKitchen(cloudKitchen);
        return ResponseEntity.ok(savedKitchen);
    }
}