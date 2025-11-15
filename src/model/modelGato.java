package model;

public class modelGato {
    //definimos tablero 3x3
    private String[][] tablero = new String[3][3]; 
    private String jugadorX = "X";
    private String jugadorO = "O";
    private String jugadorActual = jugadorX;

    // Variable para indicar si el juego ha terminado
    private boolean gameOver = false;
    private int turns = 0;

    public modelGato() {
        limpiarTablero();
    }
    // Nos reinicia el juego.
    public String[][] limpiarTablero() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                tablero[r][c] = "";
            }
        }
        jugadorActual = jugadorX;
        gameOver = false;
        turns = 0;
        return tablero;
    }

    public boolean jugarEn(int r, int c) {
        if (gameOver) return false;
        if (!tablero[r][c].equals(" ")) return false;

        tablero[r][c] = jugadorActual;
        turns++;

        if (verificarGanador()) {
            gameOver = true;
        } else if (turns == 9) {
            gameOver = true;
        } else {
            cambiarTurno();
        }

        return true;
    }

    private void cambiarTurno() {
        jugadorActual = jugadorActual.equals(jugadorX) ? jugadorO : jugadorX;
    }

    public String getJugadorActual() {
        return jugadorActual;
    }

    public String getValorEn(int r, int c) {
        return tablero[r][c];
    }

    public boolean isGameOver() {
        return gameOver;
    }

    // LÓGICA PARA GANAR EL JUEGO
    private boolean verificarGanador() {
        // filas
        for (int r = 0; r < 3; r++) {
            if (!tablero[r][0].equals("") &&
                tablero[r][0].equals(tablero[r][1]) &&
                tablero[r][1].equals(tablero[r][2])) {
                return true;
            }
        }

        // columnas
        for (int c = 0; c < 3; c++) {
            if (!tablero[0][c].equals("") &&
                tablero[0][c].equals(tablero[1][c]) &&
                tablero[1][c].equals(tablero[2][c])) {
                return true;
            }
        }

        // diagonal principal
        if (!tablero[0][0].equals("") &&
            tablero[0][0].equals(tablero[1][1]) &&
            tablero[1][1].equals(tablero[2][2])) {
            return true;
        }

        // diagonal inversa
        if (!tablero[0][2].equals("") &&
            tablero[0][2].equals(tablero[1][1]) &&
            tablero[1][1].equals(tablero[2][0])) {
            return true;
        }

        return false;

    // Aqui validamos todas las formas posibles de ganar, es decir, cualquier linea que ya conozcamos
    }

    public boolean esEmpate() {
        return turns == 9 && !hayGanador();
    }

    public boolean hayGanador() {
        return verificarGanador();
    }
    public void setValorEn(int r, int c, String jugadorActual2) {
        
        throw new UnsupportedOperationException("Unimplemented method 'setValorEn'");
    }
    public void incrementarTurno() {
        throw new UnsupportedOperationException("Unimplemented method 'incrementarTurno'");
    }
    public void setGameOver(boolean b) {
        throw new UnsupportedOperationException("Unimplemented method 'setGameOver'");
    }
    public void setJugadorActual(Object object) {
        throw new UnsupportedOperationException("Unimplemented method 'setJugadorActual'");
    }
    public int getTurns() {
        throw new UnsupportedOperationException("Unimplemented method 'getTurns'");
    }
}