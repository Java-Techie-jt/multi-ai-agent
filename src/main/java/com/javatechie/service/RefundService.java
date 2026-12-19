package com.javatechie.service;

import com.javatechie.model.RefundPolicy;
import com.javatechie.repository.RefundPolicyRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RefundService {

    private final RefundPolicyRepository repository;

    public RefundService(RefundPolicyRepository repository) {
        this.repository = repository;
    }

    public Optional<RefundPolicy> checkEligibility(String orderStatus) {
        if (orderStatus == null || orderStatus.isBlank()) {
            return Optional.empty();
        }
        return repository.findByOrderStatus(orderStatus.strip());
    }
}
