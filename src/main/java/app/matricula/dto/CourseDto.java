package app.matricula.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDto {

    private Integer id;

    @NotNull
    @Size(min = 3, max = 100)
    private String nombre;

    @NotNull
    @Size(min = 1, max = 20)
    private String siglas;

    private Boolean estado;
}
