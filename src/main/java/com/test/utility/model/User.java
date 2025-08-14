package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Basic user information")
    public class User {

        @Schema(description = "User ID", example = "101")
        public int id;

        @Schema(description = "User's full name", example = "Alice Smith")
        public String name;

        @Schema(description = "User's email address", example = "alice@example.com")
        public String email;

        @Schema(description = "User's address")
        public Address address;

        @Schema(description = "User preferences")
        public Preferences preferences;
}
