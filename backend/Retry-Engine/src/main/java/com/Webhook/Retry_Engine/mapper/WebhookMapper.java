package com.Webhook.Retry_Engine.mapper;

import com.Webhook.Retry_Engine.dto.request.WebhookRequest;
import com.Webhook.Retry_Engine.dto.response.WebhookResponse;
import com.Webhook.Retry_Engine.entity.WebhookEvent;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class WebhookMapper {

    private final ObjectMapper objectMapper;

    WebhookMapper(ObjectMapper objectMapper){

        this.objectMapper = objectMapper;
    }


    //Request --> DTO --> Entity

    public WebhookEvent toEntity(WebhookRequest reqDto){

        WebhookEvent event = new WebhookEvent();

        event.setTargetUrl(reqDto.targetUrl());
        event.setEventType(reqDto.eventType());
        String jsonPayload = objectMapper.writeValueAsString(
                reqDto.payload()
        );

        event.setPayload(jsonPayload);

        return event;
    }

    // ResponseDTO -> Entity to Response DTO

    public WebhookResponse toResponseDto(WebhookEvent event){

        return new WebhookResponse(
                event.getId(),
                event.getTargetUrl(),
                event.getEventType(),
                event.getStatus(),
                event.getAttemptCount(),
                event.getMaxAttempts(),
                event.getNextRetryAt(),
                event.getCreatedAt()

        );
    }


}
