package app.matricula.service.impl;

import app.matricula.model.Student;
import app.matricula.repository.IGenericRepository;
import app.matricula.repository.IStudentRepository;
import app.matricula.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl extends GenericServiceImpl<Student, Integer> implements IStudentService {

    private final IStudentRepository studentRepository;

    @Override
    protected IGenericRepository<Student, Integer> getRepository() {
        return studentRepository;
    }
}
