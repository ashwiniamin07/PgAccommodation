package com.mph.service;

import java.util.List;
import java.util.Optional;

import com.mph.entity.Owner;
import com.mph.entity.Place;

public interface PlaceService {
	List<Place> listAvailableByCity(Long cityId);

	List<Place> listAvailableByLocality(String locality);

	Place getPlaceDetails(Long id, boolean incrementVisitor);

	Optional<Owner> getOwnerIfAvailable(Long placeId);
}
