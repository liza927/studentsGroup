package org.example.service;

import org.example.dto.StudentsDto;

import java.util.List;

public interface StudentsService {
    List<StudentsDto> getAllStudents();
    void addStudents(StudentsDto studentsDto);
    void deleteStudents(Long id);
}

