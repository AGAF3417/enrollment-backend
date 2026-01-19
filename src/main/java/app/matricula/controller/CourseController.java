package app.matricula.controller;

import app.matricula.dto.CourseDto;
import app.matricula.model.Course;
import app.matricula.service.ICourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final ICourseService courseService;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<CourseDto>> findAll() throws Exception{
        List<CourseDto> list = courseService.finAll().stream().map(this::convertToDto).toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> findById(@PathVariable Integer id) throws Exception{
        Course course = courseService.findById(id);
        return ResponseEntity.ok(convertToDto(course));
    }

    @PostMapping
    public ResponseEntity<CourseDto> save(@Valid @RequestBody CourseDto dto) throws Exception{
        Course newCourse = courseService.save(convertToEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(newCourse));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseDto> update(@Valid @PathVariable int id, @RequestBody CourseDto dto) throws Exception{
        Course updatedCourse = courseService.update(id,convertToEntity(dto));
        return ResponseEntity.ok(convertToDto(updatedCourse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) throws Exception{
        courseService.delete(id);

        return ResponseEntity.noContent().build();
    }

    private CourseDto convertToDto(Course entity){
        return mapper.map(entity, CourseDto.class);
    }

    private Course convertToEntity(CourseDto dto){
        return mapper.map(dto, Course.class);
    }
}
