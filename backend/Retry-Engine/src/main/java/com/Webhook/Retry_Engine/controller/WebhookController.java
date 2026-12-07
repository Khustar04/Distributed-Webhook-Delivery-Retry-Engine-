package com.Webhook.Retry_Engine.controller;

import com.Webhook.Retry_Engine.dto.request.WebhookRequest;
import com.Webhook.Retry_Engine.dto.response.WebhookResponse;
import com.Webhook.Retry_Engine.service.WebhookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/send")
public class WebhookController {

    private final WebhookService webhookService;

    public WebhookController(WebhookService webhookService){
        this.webhookService = webhookService;
    }

    @PostMapping
    public ResponseEntity<WebhookResponse> createWebhook(@Valid @RequestBody WebhookRequest request){
        WebhookResponse response = webhookService.createWebhook(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
