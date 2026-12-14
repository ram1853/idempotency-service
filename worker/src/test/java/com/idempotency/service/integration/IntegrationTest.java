package com.idempotency.service.integration;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest
@Testcontainers
public abstract class IntegrationTest {

    @Container
    static final GenericContainer<?> VALKEY =
            new GenericContainer<>(
                    DockerImageName.parse("valkey/valkey:8.0"))
                    .withExposedPorts(6379);

    @DynamicPropertySource
    static void configureRedis(DynamicPropertyRegistry registry) {
        // Below properties override the ones in application.yaml
        registry.add("spring.data.redis.host", VALKEY::getHost);

        registry.add("spring.data.redis.port",
                () -> VALKEY.getMappedPort(6379));

        registry.add("spring.data.redis.ssl.enabled", () -> false);

        registry.add("cache_ttl_seconds", () -> "300");
    }
}
