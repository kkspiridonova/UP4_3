package com.example.thirdproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Collection;

@Entity
@Table(name = "marks")
public class Marks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Описание оценки не должно быть пустым")
    @Size(max = 20, message = "Описание оценки не может превышать 20 символов")
    private String description;

    @OneToMany(mappedBy = "marks", fetch = FetchType.EAGER)
    private Collection<StudentModel> studentModels;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Collection<StudentModel> getStudentModels() {
        return studentModels;
    }

    public void setStudentModels(Collection<StudentModel> studentModels) {
        this.studentModels = studentModels;
    }

}

