package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Item in an order")
public class Item {

    @Schema(description = "Product ID", example = "PROD001")
    public String productId;

    @Schema(description = "Product name", example = "Wireless Mouse")
    public String name;

    @Schema(description = "Quantity ordered", example = "2")
    public int quantity;

    @Schema(description = "Price per unit", example = "499.99")
    public double price;
}
