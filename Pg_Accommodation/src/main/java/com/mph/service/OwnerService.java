package com.mph.service;

import java.util.List;

import com.mph.entity.Owner;
import com.mph.entity.Place;

public interface OwnerService {
	Owner register(Owner owner);

	Place addPlace(Long ownerId, Place place);

	Place updatePlace(Long ownerId, Place place);

	void deletePlace(Long ownerId, Long placeId);

	Place changeAvailability(Long ownerId, Long placeId, boolean available);

	List<Place> listOwnerPlaces(Long ownerId);
}
