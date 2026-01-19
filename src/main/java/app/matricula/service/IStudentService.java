package app.matricula.service;

import app.matricula.model.Student;

import java.util.List;

public interface IStudentService extends IGenericService<Student, Integer>{
    Student save(Student student) throws Exception;
    Student update(Integer id, Student student) throws Exception;
    List<Student> finAll() throws Exception;
    Student findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
}
