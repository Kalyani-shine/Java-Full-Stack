package model;


public class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    // Constructor to create a new Student object
    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    // Converts student data to a single line for saving in students.txt
    public String toFileString() {
        return id + "," + name + "," + age + "," + course;
    }

    // Formats student data neatly when printed in the console
    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-18s | Age: %-3d | Course: %s", id, name, age, course);
    }
}