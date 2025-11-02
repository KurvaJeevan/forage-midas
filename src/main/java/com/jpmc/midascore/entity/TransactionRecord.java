package com.jpmc.midascore.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TransactionRecord {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private float amount;
	private LocalDateTime timestamp = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "sender_id")
	private UserRecord sender;

	@ManyToOne
	@JoinColumn(name = "recipient_id")
	private UserRecord recipient;
	
	private float incentive;


	public float getIncentive() {
		return incentive;
	}

	public void setIncentive(float incentive) {
		this.incentive = incentive;
	}

	@Override
	public String toString() {
		return "TransactionRecord [id=" + id + ", amount=" + amount + ", timestamp=" + timestamp + ", sender=" + sender
				+ ", recipient=" + recipient + ", incentive=" + incentive + "]";
	}

	public TransactionRecord(UserRecord sender, UserRecord recipient, float amount, float incentive) {
        this.sender = sender;
        this.recipient = recipient;
        this.amount = amount;
        this.incentive=incentive;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public float getAmount() {
		return amount;
	}

	public void setAmount(float amount) {
		this.amount = amount;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public UserRecord getSender() {
		return sender;
	}

	public void setSender(UserRecord sender) {
		this.sender = sender;
	}

	public UserRecord getRecipient() {
		return recipient;
	}

	public void setRecipient(UserRecord recipient) {
		this.recipient = recipient;
	}
	
		
	
}
