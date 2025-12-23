package com.mph.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mph.entity.Place;

public interface PlaceRepository extends JpaRepository<Place, Long> {
	List<Place> findByCityIdAndAvailableTrue(Long cityId);

	List<Place> findByLocalityIgnoreCaseAndAvailableTrue(String locality);

	List<Place> findByOwnerOwnerId(Long ownerId);
}
