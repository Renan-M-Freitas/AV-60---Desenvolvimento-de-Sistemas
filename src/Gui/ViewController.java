package Gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ViewController {
	
	//Circle
	@FXML
	private Circle myCircle;

	@FXML
	private double y;

	@FXML
	private double x;

	@FXML
	public void Left(ActionEvent e) {
		myCircle.setCenterX(x -= 10);
	}

	public void Right(ActionEvent e) {
		myCircle.setCenterX(x += 10);
	}

	@FXML
	public void Top(ActionEvent e) {
		myCircle.setCenterY(y -= 10);
	}

	@FXML
	public void Bottom(ActionEvent e) {
		myCircle.setCenterY(y += 10);
	}

	private Stage stage;
	private Scene scene;
	private Parent parent;

	public void switchScene1(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View.fxml"));
		stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	public void switchScene2(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View2.fxml"));
		stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	public void switchScene3(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View3.fxml"));
		stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

	public void switchScene4(ActionEvent e) throws IOException {
		Parent parent = FXMLLoader.load(getClass().getResource("View4.fxml"));
		stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
		scene = new Scene(parent);
		stage.setScene(scene);
		stage.show();
	}

}
