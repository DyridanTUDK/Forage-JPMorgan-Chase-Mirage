package com.jpmc.midascore.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TransactionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    private UserRecord sender;

    @ManyToOne(fetch = FetchType.EAGER)
    private UserRecord recipient;

    @Column(nullable=false)
    private float amount;

    @Column(nullable=false)
    private float incentive=0.0f;

    private LocalDateTime timestamp = LocalDateTime.now();
    protected TransactionRecord() {}
    public TransactionRecord(UserRecord sender, UserRecord recipient, float amount, float incentive) {
        this.sender = sender;
        this.recipient = recipient;
        this.amount = amount;
        this.incentive = incentive;
    }
    public Long getId() {
        return id;
    }

    public UserRecord getSender() {
        return sender;
    }
    public UserRecord getRecipient() {
        return recipient;
    }

    public float getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public float getIncentive() {
        return incentive;
    }

    @Override
    public String toString() {
        String senderName = sender != null ? sender.getName() : "null";
        String recipientName = recipient != null ? recipient.getName() : "null";
        return String.format(
                "TransactionRecord{id=%d, sender='%s', recipient='%s', amount=%.2f, incentive=%.2f, timestamp=%s}",
                id, senderName, recipientName, amount, incentive, timestamp
        );
    }

}
