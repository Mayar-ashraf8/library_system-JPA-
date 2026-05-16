/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Book;

/**
 *
 * @author hp
 */
public class BookDAO {
    public List<Integer> getAllbooksids(){
        EntityManager em=null;
        try{
        em=JPAUtil.getEntityManager();
        return em.createQuery("select b.bookId from Book b ",Integer.class).getResultList();
        }finally{
        em.close();
    }
    
}
    public Book findById(int book_id){
        EntityManager em=null;
        try{
        em=JPAUtil.getEntityManager();
        Book b=em.find(Book.class,book_id);
        return b;
    }finally{
            em.close();
            }
        
    }
   
        
        
    }
    
    
    

