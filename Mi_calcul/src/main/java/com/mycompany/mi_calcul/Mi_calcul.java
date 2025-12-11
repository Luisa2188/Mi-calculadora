/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mi_calcul;

import javax.swing.SwingUtilities;

public class Mi_calcul {
    public static void main(String[] args) {
        System.out.println("Iniciando aplicación...");
        SwingUtilities.invokeLater(() -> {
            Modelo modelo = new Modelo();
            Vista vista = new Vista();
            Controlador controlador = new Controlador(modelo, vista);
            System.out.println("Aplicación lista!");
        });
    }
}
