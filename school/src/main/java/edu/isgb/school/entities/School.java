package edu.isgb.school.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.ArrayList;
@Entity
@Table(name = "t_school")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_school")

    private Integer idSchool;
    @Column(name = "cl_name_school")


    private String name;
    @Column(name = "phone")

    private Integer phone;

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Department> departments = new ArrayList<>();


    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Student> students = new ArrayList<>();

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Instructor> instructors = new ArrayList<>();



}


