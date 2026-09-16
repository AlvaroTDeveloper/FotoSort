package com.github.alvarotdeveloper.fotoSort;

import com.github.alvarotdeveloper.fotoSort.view.FSInterfaceFX;
import javafx.application.Application;

public class Index {

	public static void main(String[] args) {
		Launcher.startApp(args);
	}

}

class Launcher {
	public static void startApp(String[] args) {
		Application.launch(FSInterfaceFX.class, args);
	}

}
