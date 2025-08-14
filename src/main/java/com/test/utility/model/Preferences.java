package com.test.utility.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "User preferences")
public class Preferences {

    @Schema(description = "Whether notifications are enabled", example = "true")
    public boolean notifications;

    @Schema(description = "Preferred theme", example = "dark")
    public String theme;

    @Schema(description = "Languages preferred by the user")
    public List<String> languages;
}
