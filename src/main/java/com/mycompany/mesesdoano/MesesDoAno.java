/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mesesdoano;

import javax.swing.JOptionPane;

/**
 *
 * @author Luiz
 */
public class MesesDoAno {

    public static void main(String[] args) {
        int MesesDoAno;

        MesesDoAno = Integer.parseInt(JOptionPane.showInputDialog("""
                                                                1 - Janeiro
                                                                2 - Fevereiro
                                                                3 - Março
                                                                4 - Abril
                                                                5 - Maio
                                                                6 - Junho
                                                                7 - Julho
                                                                8 - Agosto
                                                                9 - Setembro
                                                                10 - Outubro
                                                                11 - Novembro
                                                                12 - Dezembro
                                                                """));
        switch (MesesDoAno) {
            case 1:
                JOptionPane.showMessageDialog(null, "Janeiro");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Fevereiro");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Março");
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "Abril");
                break;
            case 5:
                JOptionPane.showMessageDialog(null, "Maio");
                break;
            case 6:
                JOptionPane.showMessageDialog(null, "Junho");
                break;
            case 7:
                JOptionPane.showMessageDialog(null, "Julho");
                break;
            case 8:
                JOptionPane.showMessageDialog(null, "Agosto");
                break;
            case 9:
                JOptionPane.showMessageDialog(null, "Setembro");
                break;
            case 10:
                JOptionPane.showMessageDialog(null, "Outubro");
                break;
            case 11:
                JOptionPane.showMessageDialog(null, "Novembro");
                break;
            case 12:
                JOptionPane.showMessageDialog(null, "Dezembro");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Digitou Errado");
                break;

        }
    }
}
