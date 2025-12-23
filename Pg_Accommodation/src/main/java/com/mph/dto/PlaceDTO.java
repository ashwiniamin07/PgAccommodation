package com.mph.dto;

import java.math.BigDecimal;

import com.mph.entity.Place;

public class PlaceDTO {
	private Long id;
	private String registrationNo;
	private BigDecimal builtUpArea;
	private BigDecimal rentAmount;
	private String city;
	private Long cityId;
	private String locality;
	private Boolean available;
	private Long visitorCount;

	public PlaceDTO() {
	}

	public PlaceDTO(Long id, String registrationNo, BigDecimal builtUpArea, BigDecimal rentAmount, String city,
			Long cityId, String locality, Boolean available, Long visitorCount) {
		this.id = id;
		this.registrationNo = registrationNo;
		this.builtUpArea = builtUpArea;
		this.rentAmount = rentAmount;
		this.city = city;
		this.cityId = cityId;
		this.locality = locality;
		this.available = available;
		this.visitorCount = visitorCount;
	} 
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public static PlaceDTO from(Place p) {
		 return new PlaceDTO( p.getPlaceId(), p.getRegistrationNo(),
		 p.getBuiltUpArea(), p.getRentAmount(), p.getCity(), p.getCityId(),
		 p.getLocality(), p.getAvailable(), p.getVisitorCount() ); }
}
