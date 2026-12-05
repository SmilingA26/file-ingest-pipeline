package com.ak.file_ingest_pipeline;

import com.ak.file_ingest_pipeline.model.PaymentRecord;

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
            int rowNum=1;           //the header is row 1
            reader.readLine();      //skip header
            String line = reader.readLine();
            while (line!=null){
                rowNum++;           //first data row now 2
                try{
                    String [] parts =line.split(",");
                    PaymentRecord payment = new PaymentRecord(parts[0],parts[1],new BigDecimal(parts[2]),LocalDate.parse(parts[3]));
                    records.add(payment);
                } catch (ArrayIndexOutOfBoundsException | NumberFormatException | DateTimeException e) {
                    System.out.println("Row " + rowNum + " skipped: " + e.getMessage());    //gives bad row
                }
                line = reader.readLine();
            }
            System.out.println(records);
        }
    }
}
