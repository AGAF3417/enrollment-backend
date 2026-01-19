package app.matricula.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDetailDto {

    @JsonBackReference
    private EnrollmentDto enrollment;

    @NotNull
    @JsonIncludeProperties(value = { "id" })
    private CourseDto curso;

    @NotNull
    @NotBlank
    @NotEmpty
    private String aula;
}
