package com.cfs.JPA02.Entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String Name;

    @OneToMany(mappedBy = "teacher",cascade = CascadeType.ALL)
    private List<Students> st=new ArrayList<>();
}
