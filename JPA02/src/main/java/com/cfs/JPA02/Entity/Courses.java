package com.cfs.JPA02.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @ManyToMany(mappedBy = "courses",cascade = CascadeType.ALL)
    @JsonIgnoreProperties("course")//to remove the recursion problem. if you we call the student then without
    // this @Json.. automatically course call and then again student call and this process will continue and it will give stackoverflow error. so to remove this we use @JsonIgnoreProperties
    private Set<Students> students=new HashSet<>();
}
