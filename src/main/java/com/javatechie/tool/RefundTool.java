package com.javatechie.tool;

import com.javatechie.service.RefundService;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class RefundTool {

    private final RefundService refundService;

    public RefundTool(RefundService refundService) {
        this.refundService = refundService;
    }

    @Tool("Check whether an order is eligible for a refund based on order status")
    public EligibilityResult checkRefundEligibility(String orderStatus) {
        return refundService.checkEligibility(orderStatus)
                .map(policy -> new EligibilityResult(
                        policy.isEligible() ? Decision.ELIGIBLE : Decision.INELIGIBLE,
                        policy.getMessage()))
                .orElseGet(() -> new EligibilityResult(
                        Decision.UNKNOWN, "Refund eligibility could not be verified."));
    }

    public enum Decision {
        ELIGIBLE, INELIGIBLE, UNKNOWN
    }

    public record EligibilityResult(Decision decision, String message) {}
}
