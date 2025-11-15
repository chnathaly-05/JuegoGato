package controller;

import model.modelGato;
import service.gatoService;
import view.ViewGato;

public class controllerGato {
    private modelGato model;
    private gatoService service;
    private ViewGato view;

    public controllerGato(modelGato model, gatoService service, ViewGato view) {
        this.model = model;
        this.service = service;
        this.view = view;

        view.setController(this);
    }

    public void jugar(int r, int c) {
        service.jugar(r, c);
        view.actualizar();
    }

    public void reiniciar() {
        service.reset();
        view.actualizar();
    }

    public modelGato getModel() {
        return model;
    }
}

