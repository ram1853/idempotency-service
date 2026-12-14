package com.idempotency.service.integration;

import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyRequestEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayProxyResponseEvent;
import com.idempotency.service.handler.ApiGwHandler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ApiGwHandlerIntegrationTest extends IntegrationTest{

    @Autowired
    private ApiGwHandler handler;

    @Test
    void shouldReserveAndCompleteRequest() {

        APIGatewayProxyRequestEvent request =
                new APIGatewayProxyRequestEvent()
                        .withResource("/idempotency/reserve")
                        .withHeaders(Map.of(
                                "Idempotency-Key", "integration-test-1"
                        ))
                        .withBody("{\"name\":\"test\"}");

        APIGatewayProxyResponseEvent response =
                handler.apply(request).block();

        assertEquals(200, response.getStatusCode());

        // Now complete the request
        request.setResource("/idempotency/complete");

        APIGatewayProxyResponseEvent completeResponse =
                handler.apply(request).block();

        assertEquals(200, completeResponse.getStatusCode());
    }
}
