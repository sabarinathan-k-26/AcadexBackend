package com.sabarinathan.Project_A_Backend.controller;

import com.sabarinathan.Project_A_Backend.model.Staff;
import com.sabarinathan.Project_A_Backend.service.StaffService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/staff")
public class StaffController {

    private final StaffService service;

    public StaffController(StaffService service) {
        this.service = service;
    }
    @PostMapping("/addStaffDetails")
    public ResponseEntity<?> addStaff(@RequestBody Staff staffData) {
        try {
            Staff savedStaff = service.addStaff(staffData);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedStaff);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}