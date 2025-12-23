package com.mph.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mph.entity.Tenant;
import com.mph.exception.ResourceNotFoundException;
import com.mph.repository.TenantRepository;

@Service
public class TenantServiceImpl implements TenantService {

	private final TenantRepository repo;

	public TenantServiceImpl(TenantRepository repo) {
		this.repo = repo;
	}

	@Override
	public Tenant register(Tenant tenant) {
		if (tenant.getAge() < 18)
			throw new IllegalArgumentException("Tenant must be 18+");
		return repo.save(tenant);
	}

	@Override
	public List<Tenant> getAllTenants() {
		return repo.findAll();
	}

	@Override
	public Tenant getTenantById(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tenant not found"));
	}

}
