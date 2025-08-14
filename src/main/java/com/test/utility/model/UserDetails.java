package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Complete user profile including orders and support tickets")
public class UserDetails {

    @Schema(description = "Basic user information")
    public User user;

    @Schema(description = "List of user's orders")
    public List<Order> orders;

    @Schema(description = "Support-related information")
    public Support support;
}