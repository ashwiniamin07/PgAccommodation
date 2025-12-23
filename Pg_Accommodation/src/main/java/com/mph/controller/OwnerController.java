package com.mph.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mph.dto.OwnerDTO;
import com.mph.dto.PlaceDTO;
import com.mph.entity.Owner;
import com.mph.entity.Place;
import com.mph.service.OwnerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/owner")
@Tag(name = "Owner Controller", description = "Endpoints for owner registration and PG place management")
public class OwnerController {
	private final OwnerService service;

	public OwnerController(OwnerService service) {
		this.service = service;
	}
	@Operation(summary = "Register owner", description = "Register a new PG owner (must be 18+)")
	@PostMapping("/register")
	public OwnerDTO register(@Valid @RequestBody Owner owner) {
		return OwnerDTO.from(service.register(owner));
	}
	@Operation(summary = "Add new PG place", description = "Owner adds a new PG place linked to their account")
	@PostMapping("/places/add")
	public PlaceDTO addPlace(@RequestParam Long ownerId, @Valid @RequestBody Place place) {
		return PlaceDTO.from(service.addPlace(ownerId, place));
	}
	@Operation(summary = "List owner places", description = "Retrieve all PG places owned by a specific owner")
	@GetMapping("/places")
	public List<PlaceDTO> listPlaces(@RequestParam Long ownerId) {
		return service.listOwnerPlaces(ownerId).stream().map(PlaceDTO::from).toList();
	}
	@Operation(summary = "Change availability", description = "Update availability status of a PG place")
	@PatchMapping("/places/{id}")
	public PlaceDTO changeAvailability(@RequestParam Long ownerId, @PathVariable Long id,
			@RequestParam boolean available) {
		return PlaceDTO.from(service.changeAvailability(ownerId, id, available));
	}
	@Operation(summary = "Edit PG place", description = "Update details of an existing PG place owned by the owner")
	@PutMapping("/places/edit")
	public PlaceDTO editPlace(@RequestParam Long ownerId, @Valid @RequestBody Place place) {
		return PlaceDTO.from(service.updatePlace(ownerId, place));
	}
	@Operation(summary = "Delete PG place", description = "Remove a PG place owned by the owner from the system") 
	@DeleteMapping("/places/delete")
	public void deletePlace(@RequestParam Long ownerId, @RequestParam Long placeId) {
		service.deletePlace(ownerId, placeId);
	}
}
