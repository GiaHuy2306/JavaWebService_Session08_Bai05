package com.ex05.model.dto;

import com.ex05.custom_annotation.MultipleOf100;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlaceOrderRequestDTO {

    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Stock code must be 3 uppercase characters"
    )
    private String stockCode;

    @Min(value = 100)
    @MultipleOf100
    private Integer quantity;

    @Positive
    private Double price;

    @NotBlank
    private String orderType;

}
