package com.alphorm;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{

	private ConfigurableApplicationContext applicationContext;
	
	public void init() {
		applicationContext= new SpringApplicationBuilder(PublisherAdminFxApplication.class).run();
	}
	@Override
	public void start(Stage stage) throws Exception {
		FXMLLoader loader= new FXMLLoader(getClass().getResource("/event.fxml"));
		loader.setControllerFactory(applicationContext::getBean);
		Scene scene = new Scene(loader.load());
		stage.setScene(scene);
		stage.setTitle("SYSTEME DE GESTION DE CONTENUS MULTIMEDIA");
		stage.show();
	}
	
	@Override
	public void stop() {
		applicationContext.close();
	}

}
