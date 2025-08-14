package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "User's address details")
public class Address {

    @Schema(description = "Street name", example = "123 Main St")
    public String street;

    @Schema(description = "City name", example = "Kolkata")
    public String city;

    @Schema(description = "Postal code", example = "700001")
    public String zipcode;
}
