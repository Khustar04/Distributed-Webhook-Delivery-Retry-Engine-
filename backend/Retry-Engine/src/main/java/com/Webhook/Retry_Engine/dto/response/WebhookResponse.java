package com.Webhook.Retry_Engine.dto.response;

import com.Webhook.Retry_Engine.entity.WebhookEvent;
import com.Webhook.Retry_Engine.enums.WebhookStatus;

import java.time.Instant;
import java.util.UUID;

public record WebhookResponse(

        UUID id,
        String targetUrl,
        String eventType,
        WebhookStatus status,
        int attemptCount,
        int maxAttemptCount,
        Instant nextRetryAt,
        Instant createdAt



) {}
