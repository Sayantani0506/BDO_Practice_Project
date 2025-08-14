package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Support information")
public class Support {

    @Schema(description = "List of support tickets")
    public List<Ticket> tickets;
}