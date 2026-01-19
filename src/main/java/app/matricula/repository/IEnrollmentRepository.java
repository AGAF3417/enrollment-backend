package app.matricula.repository;

import app.matricula.model.Enrollment;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IEnrollmentRepository extends IGenericRepository<Enrollment, Integer> {
    @Query("""
            SELECT DISTINCT
                c.nombre,
                CONCAT(s.nombres, ' ', s.apellidos)
            FROM
                Enrollment e
                JOIN e.estudiante s
                JOIN e.detalleMatricula d
                JOIN d.curso c
        """)
    List<Object[]> findEnrollmentCourseStudent();
}
