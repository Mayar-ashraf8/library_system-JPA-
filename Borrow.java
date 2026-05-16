/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 *
 * @author hp
 */
@Entity
@Table(name="borrow")
public class Borrow {
    @Id
    @Column(name="borrow_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
     private int     borrowId;

    @ManyToOne//many borrows can done by one student
   @JoinColumn(name="student_id")
    private Student student;

    @ManyToOne
   @JoinColumn(name="book_id")
    private Book  book;

    @Column(name="borrow_date")
    private String  borrowDate;
    @Column(name="return_date")
    private String returnDate;
    private boolean  status;



    public Borrow() {}

    public Borrow(Student student, Book book,
                  String borrowDate) {
        this.student = student;
        this.book     = book;
        this.borrowDate= borrowDate;
    }

    public Borrow(int borrowId, Student student, Book book,
                  String borrowDate,String returnDate, boolean status) {
        this.borrowId   = borrowId;
        this.student = student;
        this.book     = book;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status     = status;
    }



    public int getBorrowId()                      { return borrowId; }
    public void setBorrowId(int borrowId)         { this.borrowId = borrowId; }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

   

    public boolean getStatus()                     { return status; }
    public void setStatus(boolean status)          { this.status = status; }

   public int getStudentId(){
       return  student.getStudentId();

   }

   public int getBookId(){
        return book.getBookId();

   }

    @Override
    public String toString() {
        return
               "borrowId="    + borrowId   +
               ", studentId=" + student.getStudentId()  +
               ", bookId="    + book.getBookId()     +
               ", borrowDate="+ borrowDate +
               ", returnDate="+ returnDate +
               ", status="    + status +"\n";

}

}
