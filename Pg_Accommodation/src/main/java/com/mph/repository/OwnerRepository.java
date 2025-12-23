package com.mph.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mph.entity.Owner;

public interface OwnerRepository extends JpaRepository<Owner, Long>{
	Optional<Owner> findByEmail(String email);

}
