package com.sabarinathan.Project_A_Backend.repository;

import com.sabarinathan.Project_A_Backend.model.Staff;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StaffRepository extends MongoRepository<Staff, String> {

    boolean existsByEmailAddress(String emailAddress);
    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByEmailAddressAndStaffIdNot(String emailAddress, String staffId);
    boolean existsByPhoneNumberAndStaffIdNot(String phoneNumber, String staffId);
}

