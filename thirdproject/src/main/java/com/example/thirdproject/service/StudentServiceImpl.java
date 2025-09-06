package com.example.thirdproject.service;
import com.example.thirdproject.model.GroupModel;
import com.example.thirdproject.model.StudentModel;
import com.example.thirdproject.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    @Autowired
    private GroupService groupService;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return repository.findAll();
    }

    @Override
    public StudentModel createStudent(StudentModel student) {
        return repository.save(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return repository.save(student);
    }

    @Override
    public StudentModel findStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Page<StudentModel> getStudents(int page, int size, String search, Long groupId, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by("name").descending() : Sort.by("name").ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (groupId != null) {
            GroupModel group = groupService.findGroupById(groupId);
            if (search == null) search = "";
            return repository.findByGroupAndNameContainingIgnoreCase(group, search, pageable);
        } else {
            if (search == null) search = "";
            return repository.findByNameContainingIgnoreCase(search, pageable);
        }
    }

}