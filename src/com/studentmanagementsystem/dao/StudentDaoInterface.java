package com.studentmanagementsystem.dao;

import com.studentmanagementsystem.model.Student;

public interface StudentDaoInterface {
    boolean insertStudent(Student s);
    boolean delete(int roll);
    boolean update(int roll , String update , int ch , Student s);
    void showAllStudent();
    boolean showStudentById(int roll);

}
