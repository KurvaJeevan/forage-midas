package com.jpmc.midascore;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.TransactionRecordRepository;
import com.jpmc.midascore.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;


@Component
public class TransactionListener {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private TransactionRecordRepository transactionRecordRepository;
	
	private final RestTemplate restTemplate = new RestTemplate();

	static float wilburBalance;

	@KafkaListener(topics = "${general.kafka-topic}", groupId = "transaction-group")
	public void listen(Transaction transaction) {
		UserRecord sender =userRepository.findById(transaction.getSenderId());
        UserRecord recipient = userRepository.findById(transaction.getRecipientId());
        
        if (sender == null || recipient == null) {
            System.out.println("Invalid user IDs. Skipping transaction.");
            return;
        }

        if (sender.getBalance() < transaction.getAmount()) {
            System.out.println("Insufficient balance for sender: " + sender.getId());
            return;
        }
        
        Incentive incentiveResponse = restTemplate.postForObject(
                "http://localhost:8080/incentive", transaction, Incentive.class);

        float incentiveAmount = (incentiveResponse != null) ? incentiveResponse.getAmount() : 0f;
        
        sender.setBalance(sender.getBalance() - transaction.getAmount());
        recipient.setBalance(recipient.getBalance() + transaction.getAmount()+incentiveAmount);
        TransactionRecord record = new TransactionRecord(sender, recipient, transaction.getAmount(),incentiveAmount);
        transactionRecordRepository.save(record);

        userRepository.save(sender);
        userRepository.save(recipient);
        
        if(sender.getName().equals("waldorf")) {
        	wilburBalance=sender.getBalance();
        }
        else if(recipient.getName().equals("waldorf")) {
        	wilburBalance=recipient.getBalance();
        }

        System.out.println("Transaction recorded successfully.");
        System.out.println("Waldorf Balance= "+wilburBalance);
	}
}
