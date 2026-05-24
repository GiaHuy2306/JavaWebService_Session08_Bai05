package com.ex05.custom_annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MultipleOf100Validator.class)
public @interface MultipleOf100 {

    String message()
            default "Quantity must be multiple of 100";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload()
            default {};
}
