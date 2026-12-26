package com.sabarinathan.Project_A_Backend.controller;

import com.sabarinathan.Project_A_Backend.model.Staff;
import com.sabarinathan.Project_A_Backend.service.StaffService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @GetMapping("/getStaffDetails")
    public ResponseEntity<List<Staff>> getStaff() {
        return ResponseEntity.ok(service.getStaff());
    }
    @GetMapping("/particularStaff/{staffId}")
    public ResponseEntity<Staff> getParticularStaff(@PathVariable String staffId) {
        return ResponseEntity.ok(service.getParticularStaff(staffId));
    }
    @PutMapping("/updateStaff/{staffId}")
    public ResponseEntity<Staff> updateStaff(@PathVariable String staffId, @RequestBody Staff staffData) {
        Staff updatedStaff = service.updateStaff(staffId, staffData);
        return ResponseEntity.ok(updatedStaff);
    }
    @DeleteMapping("/deleteStaff/{staffId}")
    public ResponseEntity<String> deleteStaff(@PathVariable String staffId) {
        String message = service.deleteStaff(staffId);
        return ResponseEntity.ok(message);
    }
}