package com.re.ss02bt05.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Wish {
    @JsonProperty("id")
    private UUID id;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("wish_text")
    private String wishText;

    @JsonProperty("status")
    private WishStatus status;

    @JsonProperty("error_code")
    private String errorCode;

    @JsonProperty("response_message")
    private String responseMessage;

    @JsonProperty("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
}
