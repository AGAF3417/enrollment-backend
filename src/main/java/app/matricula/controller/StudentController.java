package app.matricula.controller;

import app.matricula.dto.StudentDto;
import app.matricula.model.Student;
import app.matricula.service.IStudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final IStudentService studentService;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<StudentDto>> findAll() throws Exception{
        List<StudentDto> list = studentService.finAll().stream().map(this::convertToDto).sorted(Comparator.comparing(StudentDto::getEdad)).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> findById(@PathVariable Integer id) throws Exception{
        Student student = studentService.findById(id);
        return ResponseEntity.ok(convertToDto(student));
    }

    @PostMapping
    public ResponseEntity<StudentDto> save(@Valid @RequestBody StudentDto dto) throws Exception{
        Student newStudent = studentService.save(convertToEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(newStudent));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> update(@Valid @PathVariable int id, @RequestBody StudentDto dto) throws Exception{
        Student updatedStudent = studentService.update(id,convertToEntity(dto));
        return ResponseEntity.ok(convertToDto(updatedStudent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws Exception{
        studentService.delete(id);

        return ResponseEntity.noContent().build();
    }

    private StudentDto convertToDto(Student entity){
        return mapper.map(entity, StudentDto.class);
    }

    private Student convertToEntity(StudentDto dto){
        return mapper.map(dto, Student.class);
    }
}
