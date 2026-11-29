package kpp.student.service;

import java.util.List;
import java.util.Objects;
import kpp.student.dao.StudentDAO;
import kpp.student.model.Student;

public final class StudentService {
    private final StudentDAO dao;
    public StudentService(StudentDAO dao) { this.dao = Objects.requireNonNull(dao); }
    public Student addStudent(String name, int age, String group) {
        validate(name, age, group);
        return dao.add(new Student(0, name.strip(), age, group.strip()));
    }
    public List<Student> getAllStudents() { return dao.getAll(); }
    public void updateStudent(int id, String name, int age, String group) {
        if (id <= 0) throw new IllegalArgumentException("Некоректний ID");
        validate(name, age, group);
        dao.update(new Student(id, name.strip(), age, group.strip()));
    }
    public void deleteStudent(int id) {
        if (id <= 0) throw new IllegalArgumentException("Некоректний ID");
        dao.delete(id);
    }
    private static void validate(String name, int age, String group) {
        if (name == null || name.isBlank() || group == null || group.isBlank())
            throw new IllegalArgumentException("Заповніть ім'я та групу");
        if (age <= 0) throw new IllegalArgumentException("Вік має бути додатним");
        if (name.strip().codePointCount(0, name.strip().length()) > 255
                || group.strip().codePointCount(0, group.strip().length()) > 255)
            throw new IllegalArgumentException("Ім'я та група: не більше 255 символів");
    }
}
