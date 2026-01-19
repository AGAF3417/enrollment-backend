package app.matricula.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {

    private Integer id;

    @NotNull
    private String dni;

    @NotNull
    @Size(min = 3, max = 100)
    private String nombres;

    @NotNull
    @Size(min = 3, max = 100)
    private String apellidos;

    @NotNull
    private Integer edad;
}
