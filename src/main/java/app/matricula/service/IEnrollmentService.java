package app.matricula.service;

import app.matricula.model.Enrollment;

import java.util.List;
import java.util.Map;

public interface IEnrollmentService extends IGenericService<Enrollment, Integer>{
    Enrollment save(Enrollment enrollment) throws Exception;
    Enrollment update(Integer id, Enrollment enrollment) throws Exception;
    List<Enrollment> finAll() throws Exception;
    Enrollment findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
    Map<String,List<String>> findEnrollmentCourseStudent() throws Exception;
}
