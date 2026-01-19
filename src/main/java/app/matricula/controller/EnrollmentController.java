package app.matricula.controller;

import app.matricula.model.Enrollment;
import app.matricula.service.IEnrollmentService;
import app.matricula.dto.EnrollmentDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/v1/enrollment")
@RequiredArgsConstructor
public class EnrollmentController {
    private final IEnrollmentService enrollmentService;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<EnrollmentDto>> findAll() throws Exception{
        List<EnrollmentDto> list = enrollmentService.finAll().stream().map(this::convertToDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDto> findById(@PathVariable Integer id) throws Exception{
        Enrollment enrollment = enrollmentService.findById(id);
        return ResponseEntity.ok(convertToDto(enrollment));
    }

    @PostMapping
    public ResponseEntity<EnrollmentDto> save(@Valid @RequestBody EnrollmentDto dto) throws Exception{
        Enrollment entity = convertToEntity(dto);

        entity.getDetalleMatricula()
                .forEach(d -> d.setEnrollment(entity));

        Enrollment newEnrollment = enrollmentService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(newEnrollment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentDto> update(@Valid @PathVariable int id, @RequestBody EnrollmentDto dto) throws Exception{
        Enrollment entity = convertToEntity(dto);

        entity.getDetalleMatricula()
                .forEach(d -> d.setEnrollment(entity));

        Enrollment updatedEnrollment = enrollmentService.update(id,entity);
        return ResponseEntity.ok(convertToDto(updatedEnrollment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws Exception{
        enrollmentService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/courses/with-students")
    public ResponseEntity<Map<String, List<String>>> findEnrollmentCourseStudent() throws Exception{
        Map<String, List<String>> enrollmentData = enrollmentService.findEnrollmentCourseStudent();
        return ResponseEntity.ok(enrollmentData);
    }

    private EnrollmentDto convertToDto(Enrollment entity){
        return mapper.map(entity, EnrollmentDto.class);
    }

    private Enrollment convertToEntity(EnrollmentDto dto){
        return mapper.map(dto, Enrollment.class);
    }
}
