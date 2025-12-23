package com.mph.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mph.entity.Owner;
import com.mph.entity.Place;
import com.mph.exception.ResourceNotFoundException;
import com.mph.repository.PlaceRepository;

@Service
public class PlaceServiceImpl implements PlaceService {

	private final PlaceRepository repo;

	public PlaceServiceImpl(PlaceRepository repo) {
		this.repo = repo;
	}

	@Override
	public List<Place> listAvailableByCity(Long cityId) {
		return repo.findByCityIdAndAvailableTrue(cityId);
	}

	@Override
	public List<Place> listAvailableByLocality(String locality) {
		if (locality == null || locality.isBlank())
			throw new IllegalArgumentException("Locality must be text");
		return repo.findByLocalityIgnoreCaseAndAvailableTrue(locality.trim());
	}

	@Override
	public Place getPlaceDetails(Long id, boolean incrementVisitor) {
		Place p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Place not found"));
		if (incrementVisitor) {
			p.setVisitorCount(p.getVisitorCount() + 1);
			repo.save(p);
		}
		return p;
	}

	@Override
	public Optional<Owner> getOwnerIfAvailable(Long placeId) {
		Place p = repo.findById(placeId).orElseThrow(() -> new ResourceNotFoundException("Place not found"));
		return p.getAvailable() ? Optional.of(p.getOwner()) : Optional.empty();
	}
}
