/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package app;

import config.JPAUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author hp
 */
public class Main extends Application{
    public static void main(String[] args) {
        
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent p1 = FXMLLoader.load(getClass().getResource("/Views/Borrow.fxml"));

        
        Scene sc = new Scene(p1);
        stage.setScene(sc);
         sc.getStylesheets().add(getClass().getResource("/Styles/BorrowFormStyle.css").toExternalForm());
        stage.setTitle("Library Management System");
        stage.show();
    }
    
    
    @Override
    public void stop()  {
           JPAUtil.CloseEMF();
    }

    
}
    
    

