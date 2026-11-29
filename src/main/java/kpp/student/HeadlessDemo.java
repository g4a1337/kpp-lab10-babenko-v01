package kpp.student;

import kpp.student.dao.InMemoryStudentDAO;
import kpp.student.model.Student;
import kpp.student.service.StudentService;

public final class HeadlessDemo {
    private static void check(boolean result) { if (!result) throw new AssertionError("Check failed"); }
    public static void main(String[] args) {
        StudentService service = new StudentService(new InMemoryStudentDAO());
        Student first = service.addStudent("Олена Приклад", 20, "204-ТН");
        Student second = service.addStudent("Марія Демонстрація", 19, "203-ТН");
        System.out.println("ADDED: " + first); System.out.println("ADDED: " + second);
        check(first.getId() != second.getId() && service.getAllStudents().size() == 2);
        service.updateStudent(first.getId(), "Олена Приклад", 21, "204-ТН");
        check(service.getAllStudents().getFirst().getAge() == 21);
        System.out.println("UPDATED: " + service.getAllStudents().getFirst());
        service.deleteStudent(second.getId());
        check(service.getAllStudents().size() == 1);
        boolean rejected = false;
        try { service.addStudent("Invalid", 0, "204-ТН"); } catch (IllegalArgumentException ex) { rejected = true; }
        check(rejected && service.getAllStudents().size() == 1);
        check(new StudentService(new InMemoryStudentDAO()).getAllStudents().isEmpty());
        System.out.println("CRUD, generated IDs, age validation and in-memory isolation: PASS");
    }
}
