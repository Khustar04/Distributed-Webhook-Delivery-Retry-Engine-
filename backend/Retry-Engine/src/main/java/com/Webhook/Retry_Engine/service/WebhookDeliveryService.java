package com.Webhook.Retry_Engine.service;

import com.Webhook.Retry_Engine.entity.WebhookEvent;
import com.Webhook.Retry_Engine.repository.DeliveryAttemptRepository;
import com.Webhook.Retry_Engine.repository.WebhookEventRepository;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.util.UUID;

@Service
public class WebhookDeliveryService {

    private final WebhookEventRepository webhookEventRepository;
    private final DeliveryAttemptRepository deliveryAttemptRepository;
    private final RestClient restClient;

    public WebhookDeliveryService(
            WebhookEventRepository webhookEventRepository,
            DeliveryAttemptRepository deliveryAttemptRepository,
            RestClient restClient
    ){
        this.webhookEventRepository = webhookEventRepository;
        this.deliveryAttemptRepository = deliveryAttemptRepository;
        this.restClient = restClient;
    }

    public void deliverWebhook(UUID webhookId){

        WebhookEvent event =  webhookEventRepository
                .findById(webhookId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Webhook event not found"));

        ResponseEntity<String> response = restClient
                .post()
                .uri(URI.create(event.getTargetUrl()))
                .contentType(MediaType.APPLICATION_JSON)
                .body(event.getPayload())
                .retrieve()
                .toEntity(String.class);


        System.out.println(response.getStatusCode());
        System.out.println(response.getBody());

    }
}
