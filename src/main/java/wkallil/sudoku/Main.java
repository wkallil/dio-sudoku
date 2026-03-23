package wkallil.sudoku;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import wkallil.sudoku.controller.SudokuController;

public class Main extends Application{
    
    @Override
    public void start(Stage stage) throws Exception {
        SudokuController controller = new SudokuController();
        Scene scene = new Scene(controller.getView(), 500, 500);
        
        stage.setTitle("SUDOKU");
        stage.setScene(scene);
        stage.show();
    }

    
    public static void main(String[] args) {
        launch();
    }


}