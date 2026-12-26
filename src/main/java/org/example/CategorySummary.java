package org.example;

import java.math.BigDecimal;

public record CategorySummary(String name, BigDecimal amount, int percent) {
}
