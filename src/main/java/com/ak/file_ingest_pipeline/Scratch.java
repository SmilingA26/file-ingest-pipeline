package com.ak.file_ingest_pipeline;

import com.ak.file_ingest_pipeline.model.ParseResult;
import com.ak.file_ingest_pipeline.model.PaymentRecord;
import com.ak.file_ingest_pipeline.model.RowError;
import com.ak.file_ingest_pipeline.parser.CsvParser;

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
        CsvParser parser = new CsvParser();
        ParseResult result =parser.parse(Path.of("sample.csv"));
        System.out.println(result);
    }
}
