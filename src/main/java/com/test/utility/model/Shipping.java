package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Shipping details")
public class Shipping {

    @Schema(description = "Shipping method", example = "Express")
    public String method;

    @Schema(description = "Shipping cost", example = "50.00")
    public double cost;
}