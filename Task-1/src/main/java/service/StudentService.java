package service;

import exception.StudentNotFoundException;
import model.Student;
import repository.StudentRepository;

import java.util.List;

public class StudentService {
    private final StudentRepository repository;
    private final List<Student> students;

    public StudentService() {
        this.repository = new StudentRepository();
        this.students = repository.loadAll();
    }

    public void addStudent(Student student) {
        // Check for duplicate ID
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("A student with ID " + student.getId() + " already exists!");
                return;
            }
        }
        students.add(student);
        repository.saveAll(students);
        System.out.println("Student added successfully!");
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student findStudentById(int id) throws StudentNotFoundException {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new StudentNotFoundException("Student with ID " + id + " was not found.");
    }

    public void updateStudent(int id, String newName, int newAge, String newCourse) throws StudentNotFoundException {
        Student student = findStudentById(id);
        student.setName(newName);
        student.setAge(newAge);
        student.setCourse(newCourse);
        repository.saveAll(students);
        System.out.println("Student updated successfully!");
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        Student student = findStudentById(id);
        students.remove(student);
        repository.saveAll(students);
        System.out.println("Student deleted successfully!");
    }
}
