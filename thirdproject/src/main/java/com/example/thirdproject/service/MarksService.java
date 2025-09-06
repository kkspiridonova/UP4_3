package com.example.thirdproject.service;

import com.example.thirdproject.model.Marks;

import java.util.List;

public interface MarksService {
    List<Marks> findAllMarks();
    Marks createMarks(Marks marks);
    Marks updateMarks(Marks marks);
    Marks findMarksbyId(Long id);
    void deleteMarks(Long id);
}

