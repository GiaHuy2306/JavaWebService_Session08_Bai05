package com.ex05.custom_annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MultipleOf100Validator implements ConstraintValidator<MultipleOf100, Integer> {
    @Override
    public boolean isValid(
            Integer value,
            ConstraintValidatorContext context) {

        if (value == null) {
            return false;
        }

        return value % 100 == 0;
    }
}
