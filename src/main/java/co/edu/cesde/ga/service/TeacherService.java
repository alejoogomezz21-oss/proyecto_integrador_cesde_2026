package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Teacher;

import java.util.List;

public interface TeacherService {

    Teacher create (Teacher teacher);

    boolean delete(Long teacherId);

    boolean update(Teacher teacherUpdate);

    Teacher findById(Long teacherId);

    List<Teacher> findAll();
}
