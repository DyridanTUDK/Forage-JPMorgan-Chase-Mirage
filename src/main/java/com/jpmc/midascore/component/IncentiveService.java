package com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.foundation.Incentive;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IncentiveService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String url  = "http://localhost:8080/incentive";

    public Incentive fetchIncentive(Transaction transaction){
        return restTemplate.postForObject(url, transaction, Incentive.class);
    }
}
