package com.example.thirdproject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Id;

import java.util.List;

@Entity
@Table(name = "courses")
public class CourseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название курса не должно быть пустым")
    @Size(min = 3, max = 100, message = "Название курса должно содержать от 3 до 100 символов")
    private String title;

    @NotBlank(message = "Описание курса не должно быть пустым")
    @Size(max = 255, message = "Описание курса не может превышать 255 символов")
    private String description;

    @Min(value = 1, message = "Длительность курса должна быть минимум 1 час")
    @Max(value = 500, message = "Длительность курса не может превышать 500 часов")
    private int duration;

    @OneToOne
    @JoinColumn(name = "teacher_id")
    private TeacherModel teacher;

    @ManyToMany(mappedBy = "courses")
    private List<StudentModel> students;

    @Column(name = "deleted", nullable = false)
    private Boolean deleted = false;

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public TeacherModel getTeacher() {
        return teacher;
    }

    public void setTeacher(TeacherModel teacher) {
        this.teacher = teacher;
    }

    public List<StudentModel> getStudents() {
        return students;
    }

    public void setStudents(List<StudentModel> students) {
        this.students = students;
    }
}