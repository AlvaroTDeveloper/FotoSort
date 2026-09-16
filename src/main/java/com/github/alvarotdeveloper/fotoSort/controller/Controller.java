package com.github.alvarotdeveloper.fotoSort.controller;

import java.io.File;
import com.github.alvarotdeveloper.fotoSort.model.Organizer;
import com.github.alvarotdeveloper.fotoSort.view.FSInterfaceFX;

import javafx.concurrent.Task;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

public class Controller {

	private FSInterfaceFX view;
	private String pathFolder;
	private Organizer sortingPhotos;

	public Controller(FSInterfaceFX view) {
		this.view = view;
		this.pathFolder = "";
		this.sortingPhotos = new Organizer();
		this.buttonActions();
	}

	public void buttonActions() {
		this.selectButtonAction();
		this.cleanButtonAction();
		this.sortButtonAction();
	}

	public void selectButtonAction() {
		this.view.getSelectButton().setOnAction(selectEvent -> {
			DirectoryChooser dc = new DirectoryChooser();
			dc.setTitle("Choose the folder");
			Stage auxStage = (Stage) this.view.getSelectButton().getScene().getWindow();
			File folderSelected = dc.showDialog(auxStage);
			if (folderSelected != null) {
				this.pathFolder = folderSelected.getAbsolutePath();
			}
			this.view.getPath().setText(this.pathFolder);
		});
	}

	public void cleanButtonAction() {
		this.view.getCleanButton().setOnAction(cleanEvent -> {
			this.pathFolder = "";
			this.view.getPath().setText(this.pathFolder);
			this.view.getProcessLabel().setVisible(false);
		});
	}

	public void sortButtonAction() {
		this.view.getSortButton().setOnAction(sortEvent -> {
			if (this.pathFolder.isEmpty()) {
				this.optionsForLabels(3);
				return;
			}
			if (this.sortingPhotos.getNumberPhotos(this.pathFolder) == 0) {
				this.optionsForLabels(2);
				return;
			}
			this.optionsForLabels(4);
			Task<Void> sortingTask = new Task<>() {
				@Override
				protected Void call() {
					sortingPhotos.sortPhotos(pathFolder);
					return null;
				}
			};
			sortingTask.setOnSucceeded(e -> {
				this.optionsForLabels(1);
			});

			sortingTask.setOnFailed(e -> {
				sortingTask.getException().printStackTrace();
			});
			Thread thread = new Thread(sortingTask);
			thread.setDaemon(true);
			thread.start();
		});
	}

	public void optionsForLabels(int numberOption) {
		this.view.getProcessLabel().setVisible(false);
		String nameLabel = "";
		switch (numberOption) {
		case 1:
			nameLabel = this.view.getCOMPLETED_PROCESS();
			break;
		case 2:
			nameLabel = this.view.getHAVE_NO_PROCESS();
			break;
		case 3:
			nameLabel = this.view.getNOT_SELECTED_PROCESS();
			break;
		case 4: 
			nameLabel = this.view.getPROCESSING();
			break;
		}
		this.view.getProcessLabel().setText(nameLabel);
		this.view.getProcessLabel().setVisible(true);
	}

}
