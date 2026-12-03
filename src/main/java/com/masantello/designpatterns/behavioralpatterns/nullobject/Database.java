package com.masantello.designpatterns.behavioralpatterns.nullobject;

import java.util.ArrayList;
import java.util.List;

public class Database {

    private List<String> customerNames;

    public Database() {
        this.customerNames = new ArrayList<>();
        this.customerNames.add("Adam");
        this.customerNames.add("Catarina");
        this.customerNames.add("João");
        this.customerNames.add("Maria");
        this.customerNames.add("Scarlet");
        this.customerNames.add("Michael");
    }

    public boolean exists(String name) {
        for (String customer: customerNames) {
            if (customer.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}
