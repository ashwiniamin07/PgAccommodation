package com.mph.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mph.entity.Owner;
import com.mph.entity.Place;
import com.mph.exception.AccessDeniedException;
import com.mph.exception.ResourceNotFoundException;
import com.mph.repository.OwnerRepository;
import com.mph.repository.PlaceRepository;

@Service
public class OwnerServiceImpl implements OwnerService {

	private final OwnerRepository ownerRepo;
	private final PlaceRepository placeRepo;

	public OwnerServiceImpl(OwnerRepository ownerRepo, PlaceRepository placeRepo) {
		this.ownerRepo = ownerRepo;
		this.placeRepo = placeRepo;
	}

	@Override
	public Owner register(Owner owner) {
		if (owner.getAge() < 18)
			throw new IllegalArgumentException("Owner must be 18+");
		return ownerRepo.save(owner);
	}

	@Override
	public Place addPlace(Long ownerId, Place place) {
		Owner owner = ownerRepo.findById(ownerId)
			    .orElseThrow(() -> new ResourceNotFoundException("Owner not found"));
			place.setOwner(owner);
			return placeRepo.save(place);

	}

	@Override
	public Place updatePlace(Long ownerId, Place place) {
		Owner owner = ownerRepo.findById(ownerId).orElseThrow(() -> new ResourceNotFoundException("Owner not found"));
		place.setOwner(owner);
		return placeRepo.save(place);
	}

	@Override
	public void deletePlace(Long ownerId, Long placeId) {
		Place place = placeRepo.findById(placeId).orElseThrow(() -> new ResourceNotFoundException("Place not found"));
		if (!place.getOwner().getOwnerId().equals(ownerId))
			throw new AccessDeniedException("Not your place");
		placeRepo.delete(place);
	}

	@Override
	public Place changeAvailability(Long ownerId, Long placeId, boolean available) {
		Place place = placeRepo.findById(placeId).orElseThrow(() -> new ResourceNotFoundException("Place not found"));
		if (!place.getOwner().getOwnerId().equals(ownerId))
			throw new AccessDeniedException("Not your place");
		place.setAvailable(available);
		return placeRepo.save(place);
	}

	@Override
	public List<Place> listOwnerPlaces(Long ownerId) {
		return placeRepo.findByOwnerOwnerId(ownerId);
	}

}
