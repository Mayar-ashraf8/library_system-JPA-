/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author hp
 */
@Entity
@Table(name="students")
public class Student {
    @Id
    @Column(name="student_id")
     private int    studentId;
    private String name;


    public Student() {}

    

    public Student(int studentId, String name) {
        this.studentId      = studentId;
        this.name           = name;
    }


    public int getStudentId()                        { return studentId; }
    public void setStudentId(int studentId)          { this.studentId = studentId; }

    public String getName()                          { return name; }
    public void setName(String name)                 { this.name = name; }




    @Override
    public String toString() {
        return 
               "studentId="   + studentId +
               ", name="      + name       +"}\n";
    
}
    
    
}
