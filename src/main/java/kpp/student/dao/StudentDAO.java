package kpp.student.dao;

import java.util.List;
import kpp.student.model.Student;

public interface StudentDAO {
    Student add(Student draft);
    List<Student> getAll();
    void update(Student student);
    void delete(int id);
}
