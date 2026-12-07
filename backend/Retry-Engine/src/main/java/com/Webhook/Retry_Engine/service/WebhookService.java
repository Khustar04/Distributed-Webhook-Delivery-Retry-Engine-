package com.Webhook.Retry_Engine.service;

import com.Webhook.Retry_Engine.dto.request.WebhookRequest;
import com.Webhook.Retry_Engine.dto.response.WebhookResponse;
import com.Webhook.Retry_Engine.entity.WebhookEvent;
import com.Webhook.Retry_Engine.enums.WebhookStatus;
import com.Webhook.Retry_Engine.mapper.WebhookMapper;
import com.Webhook.Retry_Engine.repository.WebhookEventRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class WebhookService {

    private final WebhookEventRepository webhookEventRepository;
    private final WebhookMapper webhookMapper;

    public WebhookService(WebhookEventRepository webhookEventRepository, WebhookMapper webhookMapper){
        this.webhookEventRepository = webhookEventRepository;
        this.webhookMapper = webhookMapper;
    }

    @Transactional
    public WebhookResponse createWebhook(WebhookRequest Req){

        WebhookEvent event = webhookMapper.toEntity(Req);

        event.setStatus(WebhookStatus.PENDING);
        event.setAttemptCount(0);
        event.setMaxAttempts(5);
        event.setNextRetryAt(Instant.now());

        WebhookEvent res = webhookEventRepository.save(event);

        return webhookMapper.toResponseDto(res);
    }
}
