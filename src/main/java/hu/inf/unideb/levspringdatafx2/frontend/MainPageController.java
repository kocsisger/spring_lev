package hu.inf.unideb.levspringdatafx2.frontend;

import hu.inf.unideb.levspringdatafx2.backend.LevSpringDataFx2Application;
import javafx.event.ActionEvent;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class MainPageController {

    BackendManager backendManager;

    public void setBackendManager(BackendManager backendManager) {
        this.backendManager = backendManager;
    }

    public void handleStartButton(ActionEvent actionEvent) {
        System.out.println("MainPageController handleStartButton");
        backendManager.start();
    }

    public void handleStopButton(ActionEvent actionEvent) {
        System.out.println("MainPageController handleStopButton");
        backendManager.stop();
    }

    public void handlePrintButton(ActionEvent actionEvent) {
        System.out.println("MainPageController handlePrintButton");
        backendManager.print();
    }
}
