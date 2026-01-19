package app.matricula.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer enrollmentId;

    @ManyToOne
    @JoinColumn(name="studentId", nullable = false, foreignKey = @ForeignKey(name = "fk_enrollment_student"))
    private Student estudiante;

    @OneToMany(mappedBy = "enrollment", cascade = CascadeType.ALL)
    private List<EnrollmentDetail> detalleMatricula;

    @Column(nullable = false)
    private LocalDateTime fechaMatricula;

    @Column(nullable = false)
    private boolean estado;
}
