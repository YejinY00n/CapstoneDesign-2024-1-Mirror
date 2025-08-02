package com.cfs.obd2logger.repository;

import java.util.Optional;

import com.cfs.obd2logger.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<User, String> {
    User findByNameAndEmail(String name, String email);
    User findByIdAndNameAndEmail(String id, String name, String email);
    Optional<User> findByDeviceId(String deviceId);
}