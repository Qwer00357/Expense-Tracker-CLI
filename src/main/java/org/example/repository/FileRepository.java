package org.example.repository;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import org.example.model.Expense;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {
    private final String filePath = "data.csv";

    public List<Expense> loadAll(){
        List<Expense> expenses = new ArrayList<>();
        try(CSVReader reader = new CSVReader(new FileReader(filePath))){
            String[] nextLine;
            while((nextLine = reader.readNext()) != null){
                int id = Integer.parseInt(nextLine[0]);
                LocalDate date = LocalDate.parse(nextLine[1]);
                String description = nextLine[2];
                int amount = Integer.parseInt(nextLine[3]);

                expenses.add(new Expense(id, date, description, amount));
            }
        }
        catch (Exception e){
            System.out.println("No existing data was found, starting fresh.");
        }
        return expenses;
    }

    public void saveAll(List<Expense> expenses){
        try(CSVWriter writer = new CSVWriter(new FileWriter(filePath))){
            for(Expense e : expenses){
                String[] line = {
                        String.valueOf(e.getID()),
                        e.getDate().toString(),
                        e.getDescription(),
                        String.valueOf(e.getAmount())
                };
                writer.writeNext(line);
            }
        }
        catch(IOException e){
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }
}
