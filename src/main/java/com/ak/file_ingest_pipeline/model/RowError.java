package com.ak.file_ingest_pipeline.model;

public record RowError(int rowNum, String reason) {
}
