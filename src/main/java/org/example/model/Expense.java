package org.example.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Expense {
    private String description;
    private int ID;
    private int amount;
    private LocalDate date;

    private List<Expense> list = new ArrayList<>();

    public Expense(int ID, String Description, int amount){
        this.description = Description;
        this.ID = ID;
        this.amount = amount;
        this.date = LocalDate.now();
    }

    public Expense(int ID, LocalDate date, String Description, int amount)
    {
        this.description = Description;
        this.ID = ID;
        this.amount = amount;
        this.date = date;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public List<Expense> getList() {
        return list;
    }

    public void setList(List<Expense> list) {
        this.list = list;
    }

    public LocalDate getDate(){
        return date;
    }

    public void sumByMonth(int Month){

    }
}
