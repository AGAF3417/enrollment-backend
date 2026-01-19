package app.matricula.service;

import app.matricula.model.Course;

import java.util.List;

public interface ICourseService extends IGenericService<Course, Integer>{
    Course save(Course course) throws Exception;
    Course update(Integer id, Course course) throws Exception;
    List<Course> finAll() throws Exception;
    Course findById(Integer id) throws Exception;
    void delete(Integer id) throws Exception;
}