package com.ak.file_ingest_pipeline.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymentRecord(String id, String payee, BigDecimal amount, LocalDate issueDate) {
}
