package view;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import controller.controllerGato;

public class ViewGato {
    int boardWidth = 600;
    int boardHeight = 650;

    JFrame frame = new JFrame("Juego de Gato");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    JButton[][] tablero = new JButton[3][3];
    String jugadorX = "X";
    String jugadorO = "O";
    String jugadorActual = jugadorX;

    boolean gameOver = false;
    int turns = 0;

    public ViewGato() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setBackground(Color.darkGray);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Arial", Font.BOLD, 50));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Tic-Tac-Toe");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.darkGray);
        frame.add(boardPanel);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton tile = new JButton();
                tablero[r][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (gameOver) return;
                        JButton tile = (JButton) e.getSource();
                        if (tile.getText() == "") {
                            tile.setText(jugadorActual);
                            turns++;
                            verificarGanador();
                            if (!gameOver) {
                                jugadorActual = jugadorActual == jugadorX ? jugadorO : jugadorX;
                                textLabel.setText(jugadorActual + "'s turn.");
                            }
                        }

                    }
                });
            }
        }
    }
    
    void verificarGanador() {
        //horizontal
        for (int r = 0; r < 3; r++) {
            if (tablero[r][0].getText() == "") continue;

            if (tablero[r][0].getText() == tablero[r][1].getText() &&
                tablero[r][1].getText() == tablero[r][2].getText()) {
                for (int i = 0; i < 3; i++) {
                    definirGanador(tablero[r][i]);
                }
                gameOver = true;
                return;
            }
        }

        //vertical
        for (int c = 0; c < 3; c++) {
            if (tablero[0][c].getText() == "") continue;
            
            if (tablero[0][c].getText() == tablero[1][c].getText() &&
                tablero[1][c].getText() == tablero[2][c].getText()) {
                for (int i = 0; i < 3; i++) {
                    definirGanador(tablero[i][c]);
                }
                gameOver = true;
                return;
            }
        }

        //diagonal
        if (tablero[0][0].getText() == tablero[1][1].getText() &&
            tablero[1][1].getText() == tablero[2][2].getText() &&
            tablero[0][0].getText() != "") {
            for (int i = 0; i < 3; i++) {
                definirGanador(tablero[i][i]);
            }
            gameOver = true;
            return;
        }

        //anti diagonal
        if (tablero[0][2].getText() == tablero[1][1].getText() &&
            tablero[1][1].getText() == tablero[2][0].getText() &&
            tablero[0][2].getText() != "") {
            definirGanador(tablero[0][2]);
            definirGanador(tablero[1][1]);
            definirGanador(tablero[2][0]);
            gameOver = true;
            return;
        }

        if (turns == 9) {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    setTie(tablero[r][c]);
                }
            }
            gameOver = true;
        }
    }

    void definirGanador(JButton tile) {
        tile.setForeground(Color.green);
        tile.setBackground(Color.gray);
        textLabel.setText(jugadorActual + " eres el ganador");
    }

    void setTie(JButton tile) {
        tile.setForeground(Color.orange);
        tile.setBackground(Color.gray);
        textLabel.setText("Gato");
    }

    public void setVisible(boolean b) {
        throw new UnsupportedOperationException("Unimplemented method 'setVisible'");
    }

    public void setController(controllerGato controllerGato) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setController'");
    }

    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }
}