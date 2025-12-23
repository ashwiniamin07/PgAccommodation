package com.mph.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Tenant {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long tenantId;
	@NotBlank
	private String name;
	@Email
	@NotBlank
	private String email;
	@NotBlank
	private String mobile;
	@Min(18)
	private int age;
	public Tenant(Long tenantId, @NotBlank String name, @Email @NotBlank String email, @NotBlank String mobile,
			@Min(18) int age) {
		super();
		this.tenantId = tenantId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.age = age;
	}
	public Tenant() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getTenantId() {
		return tenantId;
	}
	public void setTenantId(Long tenantId) {
		this.tenantId = tenantId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Tenant [tenantId=" + tenantId + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", age="
				+ age + "]";
	}
	
}
