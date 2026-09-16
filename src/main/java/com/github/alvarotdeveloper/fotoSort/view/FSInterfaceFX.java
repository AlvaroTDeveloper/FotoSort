package com.github.alvarotdeveloper.fotoSort.view;

import com.github.alvarotdeveloper.fotoSort.controller.Controller;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class FSInterfaceFX extends Application {

	private final String COMPLETED_PROCESS = "Completed!";
	private final String NOT_SELECTED_PROCESS = "Not Selected Folder";
	private final String HAVE_NO_PROCESS = "There aren't photos to sort";
	private final String PROCESSING = "Processing...";
	private Rectangle2D realSize;
	private TextField path;
	private Button selectButton;
	private Button cleanButton;
	private Button sortButton;
	private Label processLabel;

	public FSInterfaceFX() {
		this.realSize = Screen.getPrimary().getVisualBounds();
		this.path = new TextField();
		this.processLabel = new Label();
		this.selectButton = new Button("Select");
		this.cleanButton = new Button("Clean");
		this.sortButton = new Button("Sort");
	}

	@Override
	public void start(Stage primaryStage) {
		try {
			primaryStage.setTitle("FotoSort");
			primaryStage.setScene(this.mainScene());
			Controller c = new Controller(this);
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private Scene mainScene() {
		Scene mainScene = new Scene(this.mainLayOut(), this.realSize.getWidth() / 2, this.realSize.getHeight() / 2);
		mainScene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
		return mainScene;
	}

	private Parent mainLayOut() {
		VBox mlo = new VBox();
		mlo.setId("mLayOut");
		mlo.setAlignment(Pos.TOP_CENTER);
		mlo.getChildren().add(this.makeTopNode());
		mlo.getChildren().add(this.makeCenterNode());
		mlo.getChildren().add(this.makeBottomNode());
		return mlo;
	}

	private Node makeTopNode() {
		HBox panelTop = new HBox();
		panelTop.setAlignment(Pos.CENTER);
		panelTop.setId("panelTop");

		Label title = new Label("FotoSort");
		title.setFont(Font.font("Arial", FontWeight.BOLD, 64));
		title.setId("titleTop");

		panelTop.getChildren().add(title);
		return panelTop;
	}

	private Node makeCenterNode() {
		HBox panelCenter = new HBox();
		panelCenter.setId("panelCenter");
		panelCenter.setAlignment(Pos.CENTER);

		double pathSize = this.realSize.getWidth() / 4;

		this.path.editableProperty().set(false);
		this.path.setPrefWidth(pathSize);
		this.path.setMinWidth(pathSize);
		this.path.setMaxWidth(pathSize);

		panelCenter.getChildren().add(this.path);
		panelCenter.getChildren().add(this.selectButton);
		panelCenter.getChildren().add(this.cleanButton);

		return panelCenter;
	}

	private Node makeBottomNode() {
		VBox panelBottom = new VBox();
		panelBottom.setId("panelBottom");
		panelBottom.setAlignment(Pos.CENTER);
		Button sortButton = this.sortButton;
		sortButton.setId("sButton");
		this.processLabelSettings();
		panelBottom.getChildren().add(sortButton);
		panelBottom.getChildren().add(this.processLabel);
		return panelBottom;
	}

	private void processLabelSettings() {
		this.processLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));
		this.processLabel.setVisible(false);
		this.processLabel.managedProperty().bind(this.processLabel.visibleProperty());
	}

	public Rectangle2D getRealSize() {
		return realSize;
	}

	public void setRealSize(Rectangle2D realSize) {
		this.realSize = realSize;
	}

	public TextField getPath() {
		return path;
	}

	public void setPath(TextField path) {
		this.path = path;
	}

	public Button getSelectButton() {
		return selectButton;
	}

	public void setSelectButton(Button selectButton) {
		this.selectButton = selectButton;
	}

	public Button getCleanButton() {
		return cleanButton;
	}

	public void setCleanButton(Button cleanButton) {
		this.cleanButton = cleanButton;
	}

	public Button getSortButton() {
		return sortButton;
	}

	public void setSortButton(Button sortButton) {
		this.sortButton = sortButton;
	}

	public Label getProcessLabel() {
		return processLabel;
	}

	public void setProcessLabel(Label processLabel) {
		this.processLabel = processLabel;
		;
	}

	public String getCOMPLETED_PROCESS() {
		return COMPLETED_PROCESS;
	}

	public String getNOT_SELECTED_PROCESS() {
		return NOT_SELECTED_PROCESS;
	}

	public String getHAVE_NO_PROCESS() {
		return HAVE_NO_PROCESS;
	}

	public String getPROCESSING() {
		return PROCESSING;
	}

}
