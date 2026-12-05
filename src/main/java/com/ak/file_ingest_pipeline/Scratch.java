package com.ak.file_ingest_pipeline;

import com.ak.file_ingest_pipeline.model.PaymentRecord;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Scratch {
    public static void main(String[] args) throws IOException {
        Path file =Path.of("sample.csv");
        try(BufferedReader reader = Files.newBufferedReader(file)){
            List<PaymentRecord> records = new ArrayList<>();
            String line = reader.readLine();
            line = reader.readLine();
            while (line!=null){
                String [] parts =line.split(",");
                PaymentRecord payment = new PaymentRecord(parts[0],parts[1],new BigDecimal(parts[2]),LocalDate.parse(parts[3]));
                records.add(payment);
                line = reader.readLine();
            }
            System.out.println(records);
        }
    }
}
