package service;

import model.modelGato;

public class gatoService {

    private modelGato model;

    public gatoService(modelGato model) {
        this.model = model;
    }

    public boolean jugar(int r, int c) {
        if (model.isGameOver()) return false;
        if (!model.getValorEn(r, c).equals("")) return false;

        model.setValorEn(r, c, model.getJugadorActual());
        model.incrementarTurno();

        if (hayGanador()) {
            model.setGameOver(true);
            return true;
        }

        if (esEmpate()) {
            model.setGameOver(true);
            return true;
        }

        cambiarTurno();
        return true;
    }

    public void cambiarTurno() {
        String actual = model.getJugadorActual();
        model.setJugadorActual(actual.equals("X") ? "O" : "X");
    }

    public boolean esEmpate() {
        return model.getTurns() == 9 && !hayGanador();
    }

    public boolean hayGanador() {
        String[][] t = model.limpiarTablero();

        // filas
        for (int r = 0; r < 3; r++) {
            if (!t[r][0].equals("") &&
                t[r][0].equals(t[r][1]) &&
                t[r][1].equals(t[r][2])) {
                return true;
            }
        }

        // columnas
        for (int c = 0; c < 3; c++) {
            if (!t[0][c].equals("") &&
                t[0][c].equals(t[1][c]) &&
                t[1][c].equals(t[2][c])) {
                return true;
            }
        }

        // diagonal principal
        if (!t[0][0].equals("") &&
            t[0][0].equals(t[1][1]) &&
            t[1][1].equals(t[2][2])) {
            return true;
        }

        // diagonal inversa
        if (!t[0][2].equals("") &&
            t[0][2].equals(t[1][1]) &&
            t[1][1].equals(t[2][0])) {
            return true;
        }

        return false;
    }

    public void reiniciarJuego() {
        model.limpiarTablero();
    }

    public void reset() {
        throw new UnsupportedOperationException("Unimplemented method 'reset'");
    }
}
        