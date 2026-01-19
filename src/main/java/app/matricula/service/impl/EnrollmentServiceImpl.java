package app.matricula.service.impl;

import app.matricula.model.Enrollment;
import app.matricula.repository.IEnrollmentRepository;
import app.matricula.repository.IGenericRepository;
import app.matricula.service.IEnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl extends GenericServiceImpl<Enrollment, Integer> implements IEnrollmentService {

    private final IEnrollmentRepository enrollmentRepository;


    @Override
    protected IGenericRepository<Enrollment, Integer> getRepository() {
        return enrollmentRepository;
    }

    @Override
    public Map<String, List<String>> findEnrollmentCourseStudent(){
        return enrollmentRepository.findEnrollmentCourseStudent()
                .stream()
                .collect(Collectors.groupingBy(
                        r -> (String) r[0],
                        Collectors.mapping(r -> (String) r[1], Collectors.toList())
                ));
    }
}
