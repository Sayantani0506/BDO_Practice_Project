package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Wrapper class containing user details")
public class UserDetailsList {

    @Schema(description = "Detailed information about the users")
    private List<UserDetails> userDetails;
}
