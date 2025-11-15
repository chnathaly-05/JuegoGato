package com.Gato;

import controller.controllerGato;
import model.modelGato;
import service.gatoService;
import view.ViewGato;

public class appGato {

    public static void main(String[] args) {
        modelGato model = new modelGato();
        gatoService service = new gatoService(model);
        ViewGato view = new ViewGato();

        controllerGato controller = new controllerGato(model, service, view);

        view.setVisible(true);
    }
}
