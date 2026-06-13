package org.example.repository.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.dto.StudentsDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table("students") // Явно указываем имя таблицы
public class StudentsEntity {

    @Id // Говорим Spring Data, что это первичный ключ
    private Long id;

    @Column("STUDENT_GROUP") // Меняем имя колонки для базы данных
    private Long group;

    private Long course;

    public StudentsDto map(){
        return new StudentsDto(this.id, this.group, this.course);
    }
}