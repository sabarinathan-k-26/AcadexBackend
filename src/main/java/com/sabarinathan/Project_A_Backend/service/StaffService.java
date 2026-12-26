package com.sabarinathan.Project_A_Backend.service;

import com.sabarinathan.Project_A_Backend.model.Staff;
import com.sabarinathan.Project_A_Backend.repository.StaffRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StaffService {

    private final StaffRepository staffRepo;

    public StaffService(StaffRepository staffRepo) {
        this.staffRepo = staffRepo;
    }

    public Staff addStaff(Staff staffData) {

        String email = staffData.getEmailAddress().trim();
        String phoneNumber = staffData.getPhoneNumber().trim();

        if (staffRepo.existsByEmailAddress(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if (staffRepo.existsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }

        staffData.setEmailAddress(email);
        staffData.setPhoneNumber(phoneNumber);
        staffData.setStaffId(null);
        return staffRepo.save(staffData);
    }

    public List<Staff> getStaff() {
        return staffRepo.findAll();
    }

    public Staff getParticularStaff(String staffId) {
        return staffRepo.findById(staffId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found"));
    }

    public Staff updateStaff(String staffId, Staff staffData) {
        Staff existing = staffRepo.findById(staffId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found"));

        if (staffData.getEmailAddress() == null || staffData.getEmailAddress().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is required");
        }
        if (staffData.getPhoneNumber() == null || staffData.getPhoneNumber().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number is required");
        }

        String email = staffData.getEmailAddress().trim();
        String phoneNumber = staffData.getPhoneNumber().trim();

        if (staffRepo.existsByEmailAddressAndStaffIdNot(email, staffId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if (staffRepo.existsByPhoneNumberAndStaffIdNot(phoneNumber, staffId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }

        staffData.setStaffId(existing.getStaffId());
        staffData.setEmailAddress(email);
        staffData.setPhoneNumber(phoneNumber);
        return staffRepo.save(staffData);
    }

    public String deleteStaff(String staffId) {
        if (!staffRepo.existsById(staffId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found");
        }
        staffRepo.deleteById(staffId);
        return "Staff deleted successfully";
    }
}
