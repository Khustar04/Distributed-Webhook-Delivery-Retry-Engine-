package com.Webhook.Retry_Engine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record WebhookRequest (

    @NotBlank(message = "Target URL is required")
    String targetUrl,

    @NotBlank(message = "Event type is required")
    String eventType,

    @NotNull(message = "Payload is required")
    Map<String, Object> payload
)

{

}
