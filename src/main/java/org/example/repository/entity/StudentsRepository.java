package org.example.repository.entity;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class StudentsRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<StudentsEntity> studentsEntityRowMapper = (rs, rowNum) ->
            new StudentsEntity(
                    rs.getLong("id"),
                    rs.getLong("STUDENT_GROUP"),   // ← важно!
                    rs.getLong("course")
            );

    public List<StudentsEntity> findAll() {
        String sql = "SELECT id, STUDENT_GROUP, course FROM students";
        return jdbcTemplate.query(sql, studentsEntityRowMapper);
    }


    public void save(StudentsEntity studentsEntity) {
        // Проверяем, существует ли уже такой id
        String checkSql = "SELECT COUNT(*) FROM students WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(checkSql, Integer.class, studentsEntity.getId());

        if (count != null && count > 0) {
            throw new RuntimeException("Студент с ID " + studentsEntity.getId() + " уже существует");
        }

        String sql = "INSERT INTO students (id, STUDENT_GROUP, course) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                studentsEntity.getId(),
                studentsEntity.getGroup(),
                studentsEntity.getCourse()
        );
    }


    public void deleteById(Long id){
        String sql = "DELETE FROM students WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}