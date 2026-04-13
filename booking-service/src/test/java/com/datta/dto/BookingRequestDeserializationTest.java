package com.datta.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookingRequestDeserializationTest {

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Test
    void shouldDeserializeSingleDigitHour() throws Exception {
        String json = """
                {
                  "startTime": "2026-03-18T9:00:00",
                  "endTime": "2026-03-18T10:00:00",
                  "serviceIds": [1, 2]
                }
                """;

        BookingRequest request = objectMapper.readValue(json, BookingRequest.class);

        assertEquals(LocalDateTime.of(2026, 3, 18, 9, 0, 0), request.getStartTime());
        assertEquals(LocalDateTime.of(2026, 3, 18, 10, 0, 0), request.getEndTime());
    }

    @Test
    void shouldDeserializeZeroPaddedHour() throws Exception {
        String json = """
                {
                  "startTime": "2026-03-18T09:00:00",
                  "endTime": "2026-03-18T10:00:00",
                  "serviceIds": [1, 2]
                }
                """;

        BookingRequest request = objectMapper.readValue(json, BookingRequest.class);

        assertEquals(LocalDateTime.of(2026, 3, 18, 9, 0, 0), request.getStartTime());
    }
}
