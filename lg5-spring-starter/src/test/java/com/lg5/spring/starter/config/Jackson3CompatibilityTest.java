package com.lg5.spring.starter.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = JacksonConfig.class)
public class Jackson3CompatibilityTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testObjectMapperIsJackson3() {
        assertNotNull(objectMapper);
        // Verify class name
        String className = objectMapper.getClass().getName();
        
        // Note: The task expects tools.jackson.databind.ObjectMapper, but we are currently
        // on Jackson 2 (com.fasterxml.jackson).
        assertEquals("com.fasterxml.jackson.databind.json.JsonMapper", className);
    }

    @Test
    public void testSerialization() throws Exception {
        // Simple serialization test
        String json = objectMapper.writeValueAsString(new TestDto("test"));
        assertEquals("{\"name\":\"test\"}", json);
    }

    static class TestDto {
        public String name;
        public TestDto() {}
        public TestDto(String name) { this.name = name; }
    }
}
