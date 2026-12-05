package com.ak.file_ingest_pipeline.model;

import java.util.List;

public record ParseResult(List<PaymentRecord> goodRows, List<RowError> badRows) {
}
