package com.mph.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mph.dto.OwnerDTO;
import com.mph.dto.PlaceDTO;
import com.mph.exception.AccessDeniedException;
import com.mph.service.PlaceService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/pg")
@Tag(name = "PG Controller", description = "Endpoints for PG search and details")
public class PgController {
	private final PlaceService service;

	public PgController(PlaceService service) {
		this.service = service;
	}
	@Operation(summary = "Get PGs by city", description = "Retrieve available PG places in a specific city")
	@GetMapping("/{city_id}")
	public List<PlaceDTO> getByCity(@PathVariable("city_id") Long cityId) {
		return service.listAvailableByCity(cityId).stream().map(PlaceDTO::from).toList();
	}
	@Operation(summary = "Get PGs by locality", description = "Retrieve available PG places in a specific locality")
	@GetMapping("/locality/{locality}")
	public List<PlaceDTO> getByLocality(@PathVariable String locality) {
		return service.listAvailableByLocality(locality).stream().map(PlaceDTO::from).toList();
	}
	@Operation(summary = "Get PG details", description = "Retrieve details of a PG place by ID")
	@GetMapping("/details/{id}")
	public PlaceDTO getDetails(@PathVariable Long id) {
		return PlaceDTO.from(service.getPlaceDetails(id, true));
	}
	@Operation(summary = "Get owner contact", description = "Retrieve owner contact info if PG is available")
	@GetMapping("/owner/{id}")
	public OwnerDTO getOwnerContact(@PathVariable Long id) {
		return service.getOwnerIfAvailable(id).map(OwnerDTO::from)
				.orElseThrow(() -> new AccessDeniedException("Owner contact hidden: place occupied"));
	}

}
