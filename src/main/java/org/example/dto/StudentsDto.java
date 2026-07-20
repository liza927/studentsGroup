package org.example.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.repository.entity.StudentsEntity;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StudentsDto {
    private Long id;

    @NotNull(message = "Группа не может быть пустой")
    @Min(value = 100000, message = "Номер группы должно быть от 6 символов")
    private Long group;

    @NotNull(message = "Курс не может быть пустым")
    @Min(value = 1, message = "Минимальный курс — 1")
    @Max(value = 5, message = "Максимальный курс — 5")
    private Long course;

    public StudentsEntity map(){
        return new StudentsEntity(this.id,this.group, this.course);
    }
}

