package com.example.thirdproject.service;
import com.example.thirdproject.model.Marks;
import com.example.thirdproject.repository.MarksRepository;
import com.example.thirdproject.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MarksServiceImpl implements MarksService {

    private MarksRepository marksRepository;

    public MarksServiceImpl(MarksRepository repository) {
        this.marksRepository = repository;
    }

    @Override
    public List<Marks> findAllMarks() {
        return marksRepository.findAll();
    }

    @Override
    public Marks createMarks(Marks marks) {
        return marksRepository.save(marks);
    }

    @Override
    public Marks updateMarks(Marks marks) {
        return marksRepository.save(marks);
    }

    @Override
    public Marks findMarksbyId(Long id) {
        return marksRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteMarks(Long id) {
        marksRepository.deleteById(id);
    }
}