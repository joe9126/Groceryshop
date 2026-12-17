package com.joeowaga.learnrestapi.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.joeowaga.learnrestapi.Utils.PhoneNumber;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Product {
@Id
@GeneratedValue(strategy = GenerationType.UUID)
private UUID id;

@NotNull(message="Product name is required")
@NotEmpty(message="Product name cannot be empty")
private String productName;
private String description;

@NotNull(message="Price is required")
@DecimalMin(value="0.01", message="Price cannot be zero")
@Digits(integer=7, fraction=2, message="Price cannot be greater than 7 figures and 2 decimal places")
private BigDecimal price;

@NotNull(message="Brand Name is required")
@NotEmpty(message="Brand name cannot be empty")
private String brandName;

@NotNull(message="Cost Price is required")
@DecimalMin(value="0.01", message="Cost Price cannot be zero")
@Digits(integer=7, fraction=2, message="Cost price cannot be greater than 7 figures and 2 decimal places")
private BigDecimal costPrice;


@NotNull(message=" Accessories must not be empty")
@Size(min=1, message="It must have at least one accessory")
private List<String> accessories;

@Future(message="Expiry date must be in future")
private LocalDate expiry;

@Email(message="Sales rep email must be in a valid format")
private String salesRepEmail;

@PhoneNumber(message="Phone number format is invalid")
private String salesRepPhoneNumber;

public Product() {}

public  Product(UUID id, String productName,String description, BigDecimal price, String brandName, BigDecimal costPrice,
		LocalDate expiry, String salesRepEmail, String salesRepPhoneNumber) {
	this.id = id;
	this.productName = productName;
	this.brandName = brandName;
	this.description = description;
	this.price = price;
	this.costPrice = costPrice;
	this.expiry = expiry;
	this.salesRepEmail = salesRepEmail;
	this.salesRepPhoneNumber = salesRepPhoneNumber;
}

public UUID getId() {
	return id;
}

public void setId(UUID id) {
	this.id = id;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}

public BigDecimal getPrice() {
	return price;
}

public void setPrice(BigDecimal price) {
	this.price = price;
}

public String getBrandName() {
	return brandName;
}

public void setBrandName(String brandName) {
	this.brandName = brandName;
}

public void setProductName(String productName) {
	this.productName = productName;
}

public String getProductName() {
	return this.productName;
}
public LocalDate getExpiry() {
	return expiry;
}

public void setExpiry(LocalDate expiry) {
	this.expiry = expiry;
}


public String getSalesRepEmail() {
	return salesRepEmail;
}

public void setSalesRepEmail(String salesRepEmail) {
	this.salesRepEmail = salesRepEmail;
}

public BigDecimal getCostPrice() {
	return costPrice;
}

public void setCostPrice(BigDecimal costPrice) {
	this.costPrice = costPrice;
}

public List<String> getAccessories() {
	return accessories;
}

public void setAccessories(List<String> accessories) {
	this.accessories = accessories;
}

public String getSalesRepPhoneNumber() {
	return salesRepPhoneNumber;
}

public void setSalesRepPhoneNumber(String salesRepPhoneNumber) {
	this.salesRepPhoneNumber = salesRepPhoneNumber;
}


}
