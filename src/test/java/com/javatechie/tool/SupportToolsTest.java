package com.javatechie.tool;

import com.javatechie.model.RefundPolicy;
import com.javatechie.repository.RefundPolicyRepository;
import com.javatechie.service.RefundService;
import dev.langchain4j.agent.tool.Tool;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class SupportToolsTest {

    private final RefundPolicyRepository repository = mock(RefundPolicyRepository.class);
    private final RefundTool refundTool = new RefundTool(new RefundService(repository));

    @Test
    void exposesOnlyReadOnlyOrderLookup() {
        var toolNames = Arrays.stream(OrderTools.class.getDeclaredMethods())
                .filter(method -> method.isAnnotationPresent(Tool.class))
                .map(Method::getName)
                .toList();

        assertEquals(List.of("getOrderStatus"), toolNames);
    }

    @Test
    void returnsTheStoredPolicyDecisionAndMessage() {
        var eligible = new RefundPolicy();
        eligible.setEligible(true);
        eligible.setMessage("Policy allows a refund for this status.");
        var ineligible = new RefundPolicy();
        ineligible.setMessage("Policy does not allow a refund for this status.");
        when(repository.findByOrderStatus("DELAYED")).thenReturn(Optional.of(eligible));
        when(repository.findByOrderStatus("DELIVERED")).thenReturn(Optional.of(ineligible));

        assertEquals(new RefundTool.EligibilityResult(
                        RefundTool.Decision.ELIGIBLE, eligible.getMessage()),
                refundTool.checkRefundEligibility("DELAYED"));
        assertEquals(new RefundTool.EligibilityResult(
                        RefundTool.Decision.INELIGIBLE, ineligible.getMessage()),
                refundTool.checkRefundEligibility("DELIVERED"));
    }

    @Test
    void returnsUnknownIfThePolicyIsMissing() {
        when(repository.findByOrderStatus("PENDING")).thenReturn(Optional.empty());

        assertEquals(RefundTool.Decision.UNKNOWN,
                refundTool.checkRefundEligibility("PENDING").decision());
    }

    @Test
    void returnsUnknownWithoutLookingUpABlankStatus() {
        assertEquals(RefundTool.Decision.UNKNOWN,
                refundTool.checkRefundEligibility(" ").decision());
        verifyNoInteractions(repository);
    }
}
