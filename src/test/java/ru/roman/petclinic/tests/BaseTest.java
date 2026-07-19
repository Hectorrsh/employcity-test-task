package ru.roman.petclinic.tests;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;

import java.time.Duration;

public abstract class BaseTest {

    private static final int PETCLINIC_PORT = 9966;

    @SuppressWarnings("resource")
    protected static final GenericContainer<?> PETCLINIC =
            new GenericContainer<>(
                    DockerImageName.parse(
                            "springcommunity/spring-petclinic-rest"
                    )
            )
                    .withExposedPorts(PETCLINIC_PORT)
                    .waitingFor(
                            Wait.forHttp("/petclinic/actuator/health")
                                    .forStatusCode(200)
                                    .withStartupTimeout(Duration.ofMinutes(2))
                    );

    static {
        PETCLINIC.start();
    }

    @DynamicPropertySource
    static void configureApiUrl(DynamicPropertyRegistry registry) {
        registry.add(
                "api.base-url",
                () -> "http://"
                        + PETCLINIC.getHost()
                        + ":"
                        + PETCLINIC.getMappedPort(PETCLINIC_PORT)
                        + "/petclinic"
        );
    }
}