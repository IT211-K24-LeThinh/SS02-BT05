package com.re.ss02bt05.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateWishRequest {
    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("wish_text")
    private String wishText;
}
