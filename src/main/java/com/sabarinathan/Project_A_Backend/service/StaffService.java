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
        System.out.println("this is the StaffData = " + staffData);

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
}
