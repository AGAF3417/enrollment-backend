package app.matricula.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class EnrollmentDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer enrollmentDetailId;

    @ManyToOne
    @JoinColumn(name="enrollmentId", nullable = false, foreignKey = @ForeignKey(name = "fk_enrollmentDetail_enrollment"))
    private Enrollment enrollment;

    @ManyToOne
    @JoinColumn(name="courseId", nullable = false, foreignKey = @ForeignKey(name = "fk_enrollmentDetail_course"))
    private Course curso;

    @Column(nullable = false, length = 100)
    private String aula;
}
