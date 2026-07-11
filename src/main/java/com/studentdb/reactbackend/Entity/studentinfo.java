package com.studentdb.reactbackend.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import jakarta.persistence.*;

@Entity
@Table(name = "studentinfo") // Matches your exact MySQL table name
public class studentinfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <-- CRITICAL: Tells Hibernate MySQL handles the Auto-Increment (AI)
    private int ID;

    private String name;
    private String role;

    // Getters and Setters
    public int getID() { return ID; }
    public void setID(int ID) { this.ID = ID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}