package edu.isgb.school.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_department")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_department")

    private Integer idDepartment;
    @Column(name = "cl_name")


    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_PK_school") //clé etrangére vers l'école
    @JsonIgnore // évite la récursion lors de la sérialisation JSON
    private School school;


}