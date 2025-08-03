package com.clone.MetaTrader5.model;

import jakarta.persistence.*;

@Table(name="demo")
@Entity
public class Demo {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    int id;
    String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
