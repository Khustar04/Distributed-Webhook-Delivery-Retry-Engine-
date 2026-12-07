package com.Webhook.Retry_Engine.entity;

import com.Webhook.Retry_Engine.enums.AttemptStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "Delivery_attempts",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"webhook_event_id", "attempt_number"}
        )
)
@Getter
@Setter
public class DeliveryAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "webhook_event_id",
            nullable = false
    )
    private WebhookEvent webhookEvent;

    @Column(nullable = false, name = "attempt_number")
    private int attemptNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AttemptStatus status;

    private Integer httpStatusCode;

    @Column(columnDefinition = "TEXT")
    private String responseBody;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    @Column(nullable = false, updatable = false)
    private Instant attemptedAt;

    public DeliveryAttempt() {
    }

    @PrePersist
    public void onCreate() {
        if (attemptedAt == null) {
            attemptedAt = Instant.now();
        }
    }


}
