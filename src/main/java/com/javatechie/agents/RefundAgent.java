package com.javatechie.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface RefundAgent {

    @UserMessage("""
            Customer request:

            {{request}}

            Order information:

            {{orderDetails}}

            Determine the current order status
            from the order information.

            Use the refund tool to check
            whether this order is eligible for refund.

            Use the decision and policy explanation returned by the tool.
            If no verified order status or policy is available, say that
            eligibility could not be verified. Do not infer eligibility.
            This workflow does not issue refunds.
            """)
    @Agent(
            outputKey = "refundDecision",
            description = "Checks refund eligibility"
    )
    String checkRefund(@V("request") String request, @V("orderDetails") String orderDetails);


}
