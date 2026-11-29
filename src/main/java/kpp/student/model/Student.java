package kpp.student.model;

import java.util.Objects;

public final class Student {
    private final int id;
    private final String name;
    private final int age;
    private final String group;
    public Student(int id, String name, int age, String group) {
        this.id = id;
        this.name = Objects.requireNonNull(name);
        this.age = age;
        this.group = Objects.requireNonNull(group);
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGroup() { return group; }
    @Override public String toString() {
        return id + " | " + name + " | age=" + age + " | group=" + group;
    }
}
