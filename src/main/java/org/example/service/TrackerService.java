package org.example.service;

import org.example.model.Expense;
import org.example.repository.FileRepository;

import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class TrackerService {
    private final FileRepository repository;
    private List<Expense> trackerList;

    public TrackerService() {
        this.repository = new FileRepository();
        this.trackerList = repository.loadAll();
    }

    public void add(String description, int amount){
        int newID = trackerList.size() + 1;
        trackerList.add(new Expense(newID, description, amount));

        repository.saveAll(trackerList);
    }
    public void update(int ID, String description, int amount){
        for(Expense t : trackerList){
            if(t.getID() == ID){
                t.setDescription(description);
                t.setAmount(amount);
                System.out.println("Updated ID " + ID);
                return;
            }
        }
        System.out.println("ID was not found.");
    }
    public List<Expense> list(){
        return trackerList;
    }

    public void delete(int ID){
        boolean removed = trackerList.removeIf(t -> t.getID() == ID);

        if(removed){
            for(int i = 0; i < trackerList.size(); i++){
                trackerList.get(i).setID(i + 1);
            }
            repository.saveAll(trackerList);
            System.out.println("Deleted ID " + ID);
        }
        else{
            System.out.println("ID " + ID + " was not found.");
        }
    }
    public int summary(){
        int sum = 0;
        for(Expense t : trackerList){
            sum += t.getAmount();
        }
        return sum;
    }

    public int getSumByMonth(Month targetMonth){
        return trackerList.stream().filter(t->t.getDate().getMonth() == targetMonth).mapToInt(Expense::getAmount).sum();
    }

    public void getList() {
        String format = "%-5s %-15s %-20s %-10s%n";

        System.out.printf(format, "ID", "Date", "Description", "Amount");

        for(Expense t : trackerList){
            System.out.printf(format, t.getID(), t.getDate(), t.getDescription(), t.getAmount());
        }
    }
}
