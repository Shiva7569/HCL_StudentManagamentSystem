package dao;

import model.Student;

public interface StudentDAO {

    void addStudent(Student student) throws Exception;

    void deleteStudent(int id) throws Exception;

    void viewAll(String orderBy) throws Exception;
}
