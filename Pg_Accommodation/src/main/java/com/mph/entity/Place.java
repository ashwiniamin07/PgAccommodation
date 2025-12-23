package com.mph.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Place {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long placeId;
	@NotBlank
	private String registrationNo;
	@NotNull
	private BigDecimal builtUpArea;
	@NotNull
	private BigDecimal rentAmount;
	@NotBlank
	private String city;
	@NotNull
	private Long cityId;
	@NotBlank
	private String locality;
	@NotNull
	private Boolean available = true;
	@NotNull
	private Long visitorCount = 0L;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "owner_id", nullable = false)
	private Owner owner;
	public Place(Long placeId, @NotBlank String registrationNo, @NotNull BigDecimal builtUpArea,
			@NotNull BigDecimal rentAmount, @NotBlank String city, @NotNull Long cityId, @NotBlank String locality,
			@NotNull Boolean available, @NotNull Long visitorCount, Owner owner) {
		super();
		this.placeId = placeId;
		this.registrationNo = registrationNo;
		this.builtUpArea = builtUpArea;
		this.rentAmount = rentAmount;
		this.city = city;
		this.cityId = cityId;
		this.locality = locality;
		this.available = available;
		this.visitorCount = visitorCount;
		this.owner = owner;
	}
	public Place() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getPlaceId() {
		return placeId;
	}
	public void setPlaceId(Long placeId) {
		this.placeId = placeId;
	}
	public String getRegistrationNo() {
		return registrationNo;
	}
	public void setRegistrationNo(String registrationNo) {
		this.registrationNo = registrationNo;
	}
	public BigDecimal getBuiltUpArea() {
		return builtUpArea;
	}
	public void setBuiltUpArea(BigDecimal builtUpArea) {
		this.builtUpArea = builtUpArea;
	}
	public BigDecimal getRentAmount() {
		return rentAmount;
	}
	public void setRentAmount(BigDecimal rentAmount) {
		this.rentAmount = rentAmount;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Long getCityId() {
		return cityId;
	}
	public void setCityId(Long cityId) {
		this.cityId = cityId;
	}
	public String getLocality() {
		return locality;
	}
	public void setLocality(String locality) {
		this.locality = locality;
	}
	public Boolean getAvailable() {
		return available;
	}
	public void setAvailable(Boolean available) {
		this.available = available;
	}
	public Long getVisitorCount() {
		return visitorCount;
	}
	public void setVisitorCount(Long visitorCount) {
		this.visitorCount = visitorCount;
	}
	public Owner getOwner() {
		return owner;
	}
	public void setOwner(Owner owner) {
		this.owner = owner;
	}
	@Override
	public String toString() {
		return "Place [placeId=" + placeId + ", registrationNo=" + registrationNo + ", builtUpArea=" + builtUpArea
				+ ", rentAmount=" + rentAmount + ", city=" + city + ", cityId=" + cityId + ", locality=" + locality
				+ ", available=" + available + ", visitorCount=" + visitorCount + ", owner=" + owner + "]";
	}
	

}
