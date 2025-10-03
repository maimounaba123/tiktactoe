package tictactoe;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class tictactoe implements ActionListener {
	// creation des fenetres
    JFrame frame = new JFrame("Tic Tac Toe"); // fenetre principal
    JButton[] buttons = new JButton[9]; // fenetre pour creer bouton 
    boolean playerXTurn = true; // fenetre pour conaitre le tour des joueur

    // definition de la taille et autre de notre jeux 
    public tictactoe() {
        frame.setSize(400, 400);
        frame.setLayout(new GridLayout(3, 3));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].setFocusPainted(false);
            buttons[i].addActionListener(this);
            frame.add(buttons[i]);
        }

        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();
        if (!clicked.getText().equals("")) {
            return;
        }

        clicked.setText(playerXTurn ? "X" : "O");
        if (checkWin()) {
            JOptionPane.showMessageDialog(frame, "Le joueur " + (playerXTurn ? "X" : "O") + " a gagné !");
            resetGame();
        } else if (isDraw()) {
            JOptionPane.showMessageDialog(frame, "Match nul !");
            resetGame();
        }

        playerXTurn = !playerXTurn;
    }

    public boolean checkWin() {
        int[][] winConditions = {
            {0,1,2},{3,4,5},{6,7,8}, // lignes
            {0,3,6},{1,4,7},{2,5,8}, // colonnes
            {0,4,8},{2,4,6}          // diagonales
        };

        for (int[] wc : winConditions) {
            String b1 = buttons[wc[0]].getText();
            String b2 = buttons[wc[1]].getText();
            String b3 = buttons[wc[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {
                return true;
            }
        }
        return false;
    }

    public boolean isDraw() {
        for (JButton b : buttons) {
            if (b.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    public void resetGame() {
        for (JButton b : buttons) {
            b.setText("");
        }
        playerXTurn = true;
    }

    public static void main(String[] args) {
        new tictactoe();
    }
}

