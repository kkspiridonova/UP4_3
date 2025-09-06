package com.example.thirdproject.repository;

import com.example.thirdproject.model.Marks;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Repository
public class InMemoryMarks {
    private final List<Marks> MARKS = new ArrayList<>();

    public List<Marks> findAllMarks(Long id) {
        return MARKS;
    }

    public Marks findMarksbyId(Long id) {
        return MARKS
                .stream()
                .filter(element -> element.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Marks createMarks(Marks marks) {
        MARKS.add(marks);
        return marks;
    }

    public Marks updateMarks(Marks marks) {
        var studentIndex = IntStream.range(0, MARKS.size())
                .filter(index -> MARKS.get(index).getId().equals(marks.getId()))
                .findFirst()
                .orElse(-1);
        if (studentIndex == -1) {
            return null;
        }
        MARKS.set(studentIndex, marks);
        return marks;
    }

    public void deleteMarks(Long id) {
        var student = findAllMarks(id);
        if (student != null) {
            MARKS.remove(student);
        }
    }
}
