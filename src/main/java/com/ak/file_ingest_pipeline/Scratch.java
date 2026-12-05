package com.ak.file_ingest_pipeline;

import com.ak.file_ingest_pipeline.model.ParseResult;
import com.ak.file_ingest_pipeline.model.PaymentRecord;
import com.ak.file_ingest_pipeline.model.RowError;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Scratch {
    public static void main(String[] args) throws IOException {
        Path file =Path.of("sample.csv");
        try(BufferedReader reader = Files.newBufferedReader(file)){
            List<PaymentRecord> records = new ArrayList<>();
            List<RowError> errors = new ArrayList<>();     //to save bad row
            int rowNum=1;           //the header is row 1
            reader.readLine();      //skip header
            String line = reader.readLine();
            while (line!=null) {
                rowNum++;           //first data row now 2
                try {
                    String[] parts = line.split(",",-1);
                    if (parts.length != 4) {
                        throw new IllegalArgumentException("Expected 4 columns, got " + parts.length);
                    }

                    String id = parts[0].trim();
                    if (id.isEmpty()) {
                        throw new IllegalArgumentException("Missing id");
                    }

                    BigDecimal amount;
                    try {
                        amount = new BigDecimal(parts[2].trim());
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid amount: " + parts[2]);
                    }
                    if (amount.signum() <= 0) {
                        throw new IllegalArgumentException("Amount must be positive");
                    }

                    LocalDate date;
                    try {
                        date = LocalDate.parse(parts[3].trim());
                    } catch (DateTimeException e) {
                        throw new IllegalArgumentException("Invalid date: " + parts[3]);
                    }

                    records.add(new PaymentRecord(id, parts[1].trim(), amount, date));

                } catch (IllegalArgumentException e) {
                    errors.add(new RowError(rowNum, e.getMessage()));
                } catch (Exception e) {
                    errors.add(new RowError(rowNum, "Unexpected error: " + e.getMessage()));
                }
                line = reader.readLine();
            }
            System.out.println(new ParseResult(records, errors));
        }
    }
}
