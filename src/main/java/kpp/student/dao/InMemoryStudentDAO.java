package kpp.student.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kpp.student.model.Student;

public final class InMemoryStudentDAO implements StudentDAO {
    private final List<Student> students = new ArrayList<>();
    private long nextId = 1;
    @Override public synchronized Student add(Student draft) {
        if (nextId > Integer.MAX_VALUE) throw new IllegalStateException("ID exhausted");
        Student created = new Student((int) nextId++, draft.getName(), draft.getAge(), draft.getGroup());
        students.add(created);
        return created;
    }
    @Override public synchronized List<Student> getAll() { return List.copyOf(students); }
    @Override public synchronized void update(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return;
            }
        }
        throw new NoSuchElementException("Студента не знайдено: " + student.getId());
    }
    @Override public synchronized void delete(int id) {
        if (!students.removeIf(s -> s.getId() == id))
            throw new NoSuchElementException("Студента не знайдено: " + id);
    }
}
