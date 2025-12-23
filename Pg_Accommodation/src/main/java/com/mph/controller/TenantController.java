package com.mph.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mph.dto.TenantDTO;
import com.mph.entity.Tenant;
import com.mph.service.TenantService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/tenant")
@Tag(name = "Tenant Controller", description = "Endpoints for tenant registration and retrieval")
public class TenantController {
	private final TenantService service;

	public TenantController(TenantService service) {
		this.service = service;
	}
	@Operation(summary = "Register tenant", description = "Register a new tenant (must be 18+)")
	@PostMapping("/register")
	public TenantDTO register(@Valid @RequestBody Tenant tenant) {
		return TenantDTO.from(service.register(tenant));
	}
	@Operation(summary = "Get tenant by ID", description = "Retrieve tenant details by ID")
	@GetMapping("/{id}")
	public TenantDTO getTenant(@PathVariable Long id) {
		return TenantDTO.from(service.getTenantById(id));
	}
	@Operation(summary = "List all tenants", description = "Retrieve all registered tenants")
	@GetMapping
	public List<TenantDTO> getAll() {
		return service.getAllTenants().stream().map(TenantDTO::from).toList();
	}
}
