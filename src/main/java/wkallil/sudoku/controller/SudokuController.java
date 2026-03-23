package wkallil.sudoku.controller;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import wkallil.sudoku.ui.SudokuBoard;

public class SudokuController {
    private final SudokuBoard board;
    private final GridPane grid;
    private final TextField[][] fields;


    public SudokuController() {

        this.board = new SudokuBoard();
        this.grid = new GridPane();
        this.fields = new TextField[9][9];

        buildGrid();
        loadNewGame();
    }

    public VBox getView() {
        Button newGame = new Button("Novo Jogo");
        Button restart = new Button("Reiniciar");

        newGame.setOnAction(e -> loadNewGame());
        restart.setOnAction(e -> restartGame());

        HBox buttons = new HBox(10, newGame, restart);
        buttons.setPadding(new Insets(10));

        VBox root = new VBox(10, buttons, grid);
        root.setPadding(new Insets(10));

        grid.setAlignment(Pos.CENTER);


        return root;        
    }


    private void buildGrid() {
        grid.setGridLinesVisible(true);

        for (int row = 0; row < fields.length; row++) {
            for (int col = 0; col < fields.length; col++) {
                TextField field = new TextField();
                field.setPrefSize(50, 50);
                field.setAlignment(Pos.CENTER);

                final int r = row;
                final int c = col;

                field.textProperty().addListener((obs, oldVal, newVal) -> {
                    if (!newVal.matches("[1-9]?")) {
                        showInvalidNumberAlert();
                        field.setText(oldVal);
                        return;
                    }

                    int value = newVal.isEmpty() ? 0 : Integer.parseInt(newVal);
                    board.setValue(r, c, value);
                    validate();
                });

                fields[row][col] = field;
                grid.add(field, col, row);
            }
        }
    }

    private void showInvalidNumberAlert() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Valor Inválido");
        alert.setHeaderText(null);
        alert.setContentText("Número Inválido! Digite um valor entre 1 e 9");
        alert.showAndWait();
    }

    private void validate() {
        for (int row = 0; row < fields.length; row++) {
            for (int col = 0; col < fields.length; col++) {
                TextField field = fields[row][col];

                if (board.isInvalid(row, col)) {
                    field.setStyle("-fx-background-color: #ffcccc;");
                } else {
                    field.setStyle("");
                }
            }
        }
    }

    private void restartGame() {
        board.reset();
        refreshUI();
    }

    private void loadNewGame() {
        board.generate();
        refreshUI();
    }

    private void refreshUI() {
        for (int row = 0; row < fields.length; row++) {
            for (int col = 0; col < fields.length; col++) {
                int value = board.getValue(row, col);
                fields[row][col].setText(value == 0 ? "" : String.valueOf(value));
            }
        }
        validate();
    }
    

}
