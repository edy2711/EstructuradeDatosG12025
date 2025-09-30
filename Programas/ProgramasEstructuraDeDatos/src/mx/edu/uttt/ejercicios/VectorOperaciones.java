package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class VectorOperaciones {
    private int[] a;
    private int[] b;
    private int[] c;
    private int n;

    public VectorOperaciones(int n) {
        this.n = n;
        a = new int[n];
        b = new int[n];
        c = new int[n];
    }

    public void llenarVectores() {
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de A[" + i + "]:"));
            b[i] = Integer.parseInt(JOptionPane.showInputDialog("Introduce el valor de B[" + i + "]:"));
        }
    }

    public void sumarVectores() {
        for (int i = 0; i < n; i++) {
            c[i] = a[i] + b[i];
        }
    }

    public String imprimirResultado() {
        StringBuilder sb = new StringBuilder("Vector resultante C:\n");
        for (int i = 0; i < n; i++) {
            sb.append("C[").append(i).append("] = ").append(c[i]).append("\n");
        }
        return sb.toString();
    }
}
