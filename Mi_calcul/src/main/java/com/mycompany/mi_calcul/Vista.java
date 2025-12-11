/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mi_calcul;

import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {
    public JTextField pantalla;
    public JButton[] botonesNum;
    public JButton btnSuma, btnResta, btnMult, btnDiv;
    public JButton btnIgual, btnClear, btnPorc;
    
    public Vista() {
        setTitle("Calculadora");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        
        pantalla = new JTextField();
        pantalla.setFont(new Font("Arial", Font.BOLD, 24));
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setEditable(false);
        add(pantalla, BorderLayout.NORTH);
        
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(5, 4, 5, 5));
        
        botonesNum = new JButton[10];
        for (int i = 0; i < 10; i++) {
            botonesNum[i] = new JButton(String.valueOf(i));
            botonesNum[i].setFont(new Font("Arial", Font.BOLD, 20));
        }
        
        btnClear = new JButton("C");
        btnPorc = new JButton("%");
        btnDiv = new JButton("/");
        btnMult = new JButton("*");
        btnResta = new JButton("-");
        btnSuma = new JButton("+");
        btnIgual = new JButton("=");
        
        Font fuente = new Font("Arial", Font.BOLD, 20);
        btnClear.setFont(fuente);
        btnPorc.setFont(fuente);
        btnDiv.setFont(fuente);
        btnMult.setFont(fuente);
        btnResta.setFont(fuente);
        btnSuma.setFont(fuente);
        btnIgual.setFont(fuente);
        
        panelBotones.add(btnClear);
        panelBotones.add(btnPorc);
        panelBotones.add(new JLabel(""));
        panelBotones.add(btnDiv);
        
        panelBotones.add(botonesNum[7]);
        panelBotones.add(botonesNum[8]);
        panelBotones.add(botonesNum[9]);
        panelBotones.add(btnMult);
        
        panelBotones.add(botonesNum[4]);
        panelBotones.add(botonesNum[5]);
        panelBotones.add(botonesNum[6]);
        panelBotones.add(btnResta);
        
        panelBotones.add(botonesNum[1]);
        panelBotones.add(botonesNum[2]);
        panelBotones.add(botonesNum[3]);
        panelBotones.add(btnSuma);
        
        panelBotones.add(botonesNum[0]);
        panelBotones.add(new JLabel(""));
        panelBotones.add(new JLabel(""));
        panelBotones.add(btnIgual);
        
        add(panelBotones, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
    
  