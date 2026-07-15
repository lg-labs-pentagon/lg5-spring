package com.lg5.spring.starter.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Jackson3CompatibilityTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(JacksonConfig.class, JacksonAutoConfiguration.class));

    @Test
    void providesJackson3ObjectMapper() {
        contextRunner.run(context -> {
            JsonMapper objectMapper = context.getBean(JsonMapper.class);
            assertNotNull(objectMapper);
            assertEquals("tools.jackson.databind.json.JsonMapper", objectMapper.getClass().getName());
            assertTrue(objectMapper.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        });
    }

    @Test
    void serializesAndReadsCaseInsensitiveProperties() {
        contextRunner.run(context -> {
            JsonMapper objectMapper = context.getBean(JsonMapper.class);
            assertEquals("{\"name\":\"test\"}", objectMapper.writeValueAsString(new TestDto("test")));
            assertEquals("legacy", objectMapper.readValue("{\"NAME\":\"legacy\"}", TestDto.class).name);
        });
    }

    static class TestDto {
        public String name;
        public TestDto() {}
        public TestDto(String name) { this.name = name; }
    }
}
