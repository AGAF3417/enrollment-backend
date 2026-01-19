package app.matricula.service.impl;

import app.matricula.model.Course;
import app.matricula.repository.ICourseRepository;
import app.matricula.repository.IGenericRepository;
import app.matricula.service.ICourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends GenericServiceImpl<Course, Integer> implements ICourseService {

    private final ICourseRepository courseRepository;

    @Override
    protected IGenericRepository<Course, Integer> getRepository() {
        return courseRepository;
    }
}
