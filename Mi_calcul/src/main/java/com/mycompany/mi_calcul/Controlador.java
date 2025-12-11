/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.mi_calcul;

public class Controlador {
    private Modelo modelo;
    private Vista vista;
    private double num1 = 0;
    private String operacion = "";
    
    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        agregarEventos();  // ← Esto debe estar aquí
    }
    
    private void agregarEventos() {
        // Botones numéricos
        for (int i = 0; i < 10; i++) {
            final int n = i;
            vista.botonesNum[i].addActionListener(e -> {
                vista.pantalla.setText(vista.pantalla.getText() + n);
                System.out.println("Botón " + n + " presionado");  // Debug
            });
        }
        
        vista.btnClear.addActionListener(e -> {
            vista.pantalla.setText("");
            num1 = 0;
            operacion = "";
            System.out.println("Clear presionado");  // Debug
        });
        
        vista.btnSuma.addActionListener(e -> {
            guardarOperacion("+");
            System.out.println("Suma presionada");  // Debug
        });
        
        vista.btnResta.addActionListener(e -> {
            guardarOperacion("-");
            System.out.println("Resta presionada");  // Debug
        });
        
        vista.btnMult.addActionListener(e -> {
            guardarOperacion("*");
            System.out.println("Multiplicación presionada");  // Debug
        });
        
        vista.btnDiv.addActionListener(e -> {
            guardarOperacion("/");
            System.out.println("División presionada");  // Debug
        });
        
        vista.btnPorc.addActionListener(e -> {
            guardarOperacion("%");
            System.out.println("Porcentaje presionado");  // Debug
        });
        
        vista.btnIgual.addActionListener(e -> {
            calcular();
            System.out.println("Igual presionado");  // Debug
        });
    }
    
    private void guardarOperacion(String op) {
        if (!vista.pantalla.getText().isEmpty()) {
            num1 = Double.parseDouble(vista.pantalla.getText());
            operacion = op;
            vista.pantalla.setText("");
            System.out.println("Operación guardada: " + num1 + " " + op);  // Debug
        }
    }
    
    private void calcular() {
        if (vista.pantalla.getText().isEmpty()) return;
        
        double num2 = Double.parseDouble(vista.pantalla.getText());
        double res = 0;
        
        switch (operacion) {
            case "+": 
                res = modelo.sumar(num1, num2); 
                break;
            case "-": 
                res = modelo.restar(num1, num2); 
                break;
            case "*": 
                res = modelo.multiplicar(num1, num2); 
                break;
            case "/": 
                res = modelo.dividir(num1, num2); 
                break;
            case "%":
                res = modelo.porcentaje(num1, num2);
                break;
        }
        
        System.out.println("Resultado: " + res);  // Debug
        vista.pantalla.setText(String.valueOf(res));
        operacion = "";
    }
}