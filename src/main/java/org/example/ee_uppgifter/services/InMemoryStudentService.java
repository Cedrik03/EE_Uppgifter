package org.example.ee_uppgifter.services;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.example.ee_uppgifter.model.Student;

import java.util.HashMap;
import java.util.Map;

@Service
@Profile("dev")
public class InMemoryStudentService implements StudentService {

    private final Map<Long, Student> students = new HashMap<>();

    public InMemoryStudentService() {
        students.put(1L, new Student(1L, "Amanda"));
        students.put(2L, new Student(2L, "Cedrik"));
    }

    @Override
    public String getStudentInfo(Long id) {
        Student student = students.get(id);
        if (student != null) {
            return "Student: " + student.getName() + " (ID: " + student.getId() + ")";
        } else {
            return "Student not found.";
        }
    }
}
