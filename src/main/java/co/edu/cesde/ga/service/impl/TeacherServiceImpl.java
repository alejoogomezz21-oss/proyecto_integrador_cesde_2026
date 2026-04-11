package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Teacher;
import co.edu.cesde.ga.repository.TeacherRepository;
import co.edu.cesde.ga.service.TeacherService;
import java.util.List;

public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;


    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Teacher create(Teacher teacher) {

        if (isInvalidTeacher(teacher) || teacherRepository.existsByDocumentNumber(teacher.getDocumentNumber())) {
            return null;
        }
        return teacherRepository.create(teacher);
    }

    @Override
    public boolean delete(Long teacherId) {
        if (teacherId == null || teacherId < 0L) {
            return false;
        }

        if (teacherRepository.findById(teacherId) == null) {
            return false;
        }
        return teacherRepository.delete(teacherId);
    }

    @Override
    public boolean update(Teacher teacherUpdate) {
        if (teacherUpdate == null || isInvalidTeacher(teacherUpdate) || teacherUpdate.getTeacherId() == null) {
            return false;
        }
        return teacherRepository.update(teacherUpdate);
    }

    @Override
    public Teacher findById(Long teacherId) {
        if (teacherId == null || teacherId < 0L) {
            return null;
        }
        return teacherRepository.findById(teacherId);
    }

    @Override
    public List<Teacher> findAll() {
        return teacherRepository.findAll();
    }

    private boolean isInvalidTeacher(Teacher teacher) {
        return teacher == null
                || !isNotBlank(teacher.getDocumentNumber())
                || !isNotBlank(teacher.getFirstName())
                || !isNotBlank(teacher.getLastName());
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }
}