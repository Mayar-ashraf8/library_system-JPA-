/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Borrow;

/**
 *
 * @author hp
 */
public class BorrowDAO {
    public List<Borrow> findAll(){
     EntityManager em=null;
     try{
      em=JPAUtil.getEntityManager();
       return  em.createQuery("SELECT b FROM Borrow b",Borrow.class).getResultList();
      
     }finally{
         em.close();
     }
     
    }
    
    public boolean insertOne(Borrow b){
       EntityManager em=null;
     try{
      em=JPAUtil.getEntityManager();
      em.getTransaction().begin();
      em.persist(b);
      em.getTransaction().commit();
      return true;
     }catch(Exception c){
         return false;
     }
     finally{
         em.close();
     }
       
    }
    
    
    public boolean updateOne(Borrow b){
        EntityManager em=null;
     try{
      em=JPAUtil.getEntityManager();
      em.getTransaction().begin();
      em.merge(b);
      em.getTransaction().commit();
      return true;
     }catch(Exception c){
         return false;
     }
     finally{
         em.close();
     } 
    }
    
    
    public boolean deleteOne(Borrow b){//detached
         EntityManager em=null;
     try{
      em=JPAUtil.getEntityManager();
      em.getTransaction().begin();
      Borrow managedBorrow=em.merge(b);//to be managed
      em.remove(managedBorrow);
      em.getTransaction().commit();
      return true;
     }catch(Exception c){
         return false;
     }
     finally{
         em.close();
     }
    }
    
   //-------------------------------new method to find borrowed books
   public List<Borrow> BorrowedBooks() {
        EntityManager em=null;
        try{
      em=JPAUtil.getEntityManager();
     return em.createQuery("select b from Borrow b where b.status=false",Borrow.class).getResultList();
        }finally{
          
         em.close();
     }
     
        }
    
    
   // ------------------------------------new metod to search by id
    public List<Borrow> searching(int bookId, int studentId) {
      EntityManager em=null;
        try{
      em=JPAUtil.getEntityManager();
     return em.createQuery("select b from Borrow b where b.book.bookId = "
             + ":bookId AND b.student.studentId = :studentId"
             ,Borrow.class).setParameter("bookId", bookId).setParameter("studentId", studentId)
             .getResultList();
        }finally{
          
         em.close();
     }   
        
    }
   
}