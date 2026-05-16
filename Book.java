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
@Table(name="books")
public class Book {
    @Id
    @Column(name="book_id")
     private int bookId;
    private String title;

    
    public Book() {}

    public Book(String title ) {
        this.title= title;
    }

    public Book(int bookId, String title) {
        this.bookId= bookId;
        this.title= title;
    }


    public int getBookId()                        { return bookId; }
    public void setBookId(int bookId)             { this.bookId = bookId; }

    public String getTitle()                      { return title; }
    public void setTitle(String title)            { this.title = title; }



    @Override
    public String toString() {
        return "bookId="    + bookId+
               ", title="   + title+"\n";
    }
  
}
