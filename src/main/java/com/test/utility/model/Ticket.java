package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Support ticket details")
public class Ticket {

    @Schema(description = "Ticket ID", example = "TCKT7890")
    public String ticketId;

    @Schema(description = "Issue description", example = "Login not working")
    public String issue;

    @Schema(description = "Current status of the ticket", example = "Open")
    public String status;
}