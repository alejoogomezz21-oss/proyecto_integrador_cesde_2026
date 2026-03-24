package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.models.Teacher;

import java.awt.*;
import java.util.List;

public interface TeacherRepository {

    Teacher create (Teacher teacher);

    boolean delete(Long teacherId);

    boolean update(Teacher teacherUpdate);

    Teacher findById(Long teacherId);

    List<Teacher> findAll();

    Teacher findByDocumentNumber(String documentNumber);
    boolean existsByDocumentNumber(String documentNumber);

    boolean existsById(Long teacherId);
}
