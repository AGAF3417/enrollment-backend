package app.matricula.dto;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentDto {

    private Integer enrollmentId;

    @NotNull
    @JsonIncludeProperties(value = { "id" })
    private StudentDto estudiante;

    @NotNull
    @JsonManagedReference
    private List<EnrollmentDetailDto> detalleMatricula;

    @NotNull
    private LocalDateTime fechaMatricula;

    @NotNull
    private Boolean estado;
}
