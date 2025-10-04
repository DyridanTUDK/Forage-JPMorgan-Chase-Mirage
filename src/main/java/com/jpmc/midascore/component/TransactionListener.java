package com.jpmc.midascore.component;


import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.repository.UserRepository;
import com.jpmc.midascore.repository.TransactionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.util.List;
import java.util.ArrayList;

@Component
public class TransactionListener {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRecordRepository transactionRecordRepository;

    @Autowired
    private IncentiveService incentiveService;


    @KafkaListener(topics = "${general.kafka-topic}", groupId = "midas-core-group")
    public void listen(Transaction transaction){
        System.out.println("Received Transaction: " + transaction);
        UserRecord sender = userRepository.findById(transaction.getSenderId());
        UserRecord recipient = userRepository.findById(transaction.getRecipientId());

        if(sender!=null && recipient!=null && sender.getBalance()>=transaction.getAmount()){
//           // update balacen
            Incentive incentive = incentiveService.fetchIncentive(transaction);
            transaction.setIncentive((float)incentive.getAmount());
            sender.setBalance(sender.getBalance()-transaction.getAmount());
            recipient.setBalance(recipient.getBalance()+transaction.getAmount()+transaction.getIncentive());

            //save updated users
            userRepository.save(sender);
            userRepository.save(recipient);

            TransactionRecord record = new TransactionRecord(sender,recipient,transaction.getAmount(), transaction.getIncentive());
            transactionRecordRepository.save(record);
            System.out.println("Transaction sent!" + transaction);
            System.out.println(sender.getName());
            System.out.println(recipient.getName());
        }
        else{
            System.out.println("Invalid Transaction discarded" + transaction);
        }
        getWilburBalanceByID(9);
    }

    public void getWilburBalanceByID(long wilburID){
        UserRecord sender = userRepository.findById(wilburID);
        if(sender!=null){
            System.out.println(sender.getBalance());
        }
    }
}
