package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.StudentsDto;
import org.example.repository.entity.StudentsEntity;
import org.example.repository.entity.StudentsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentsServiceImpl implements StudentsService {

    private final StudentsRepository studentsRepository;

    @Override
    public List<StudentsDto> getAllStudents() {
        return studentsRepository.findAll().stream().map(StudentsEntity::map).toList();
    }

    @Override
    public void addStudents(StudentsDto studentsDto) {
        StudentsEntity studentsEntity = studentsDto.map();
        studentsRepository.save(studentsEntity);
    }

    @Override
    public void deleteStudents(Long id) {
        studentsRepository.deleteById(id);
    }
}

