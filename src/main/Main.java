package main;

import controller.controllerGato;
import model.modelGato;
import service.gatoService;
import view.ViewGato;

public class Main {
    public static void main(String[] args) {
        modelGato model = new modelGato();
        gatoService service = new gatoService(model);
        ViewGato view = new ViewGato();

        new controllerGato(model, service, view);

        view.setVisible(true);
    }
}
