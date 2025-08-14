package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Order details")
public class Order {

    @Schema(description = "Order ID", example = "ORD123456")
    public String orderId;

    @Schema(description = "Order date", example = "2025-08-01")
    public String date;

    @Schema(description = "List of items in the order")
    public List<Item> items;

    @Schema(description = "Shipping information")
    public Shipping shipping;
}