package com.joeowaga.learnrestapi.Utils;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneNumberValidator implements ConstraintValidator<PhoneNumber, String> {
	private static final String PHONE_PATTERN = "^(\\+254[\\-\\s]?|0)[17][0-9]{8}$";
	@Override
	public boolean isValid(String phoneNumber, ConstraintValidatorContext constraintValidator) {
		if(phoneNumber == null || phoneNumber.isBlank()) {
			return false;
		}
		
		return phoneNumber.matches(PHONE_PATTERN);
	}
}
