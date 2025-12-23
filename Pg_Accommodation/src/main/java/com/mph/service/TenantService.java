package com.mph.service;

import java.util.List;

import com.mph.entity.Tenant;

public interface TenantService {
	Tenant register(Tenant tenant);

	List<Tenant> getAllTenants();

	Tenant getTenantById(Long id);
}
