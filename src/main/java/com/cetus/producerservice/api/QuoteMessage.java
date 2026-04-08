package com.cetus.producerservice.api;

import java.math.BigDecimal;
import java.time.Instant;

public record QuoteMessage(
        String ticker,
        BigDecimal price,
        Instant timestamp
) {
}
