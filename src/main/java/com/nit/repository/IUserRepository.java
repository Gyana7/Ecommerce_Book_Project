package com.nit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.UserRegister;

@Repository
public interface IUserRepository extends JpaRepository<UserRegister, Integer> {
	Optional<UserRegister>findByemail(String email);

}
