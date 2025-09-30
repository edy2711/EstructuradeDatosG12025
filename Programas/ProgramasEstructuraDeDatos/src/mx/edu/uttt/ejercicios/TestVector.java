package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestVector {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Introduce el tamaño de los vectores:"));
        VectorOperaciones vo = new VectorOperaciones(n);

        vo.llenarVectores();
        vo.sumarVectores();

        JOptionPane.showMessageDialog(null, vo.imprimirResultado());
    }
}
