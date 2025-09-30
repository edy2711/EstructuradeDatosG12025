package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class promedioVector{

    public promedioVector(int n) {
    }

    public static void main(String[] args) {
        // 1. Leer tamaño del vector
        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de valores:"));
        double[] valores = new double[n];

        // 2. Llenar vector con valores
        for (int i = 0; i < n; i++) {
            valores[i] = Double.parseDouble(JOptionPane.showInputDialog("Valor " + (i + 1) + ":"));
        }

        // 3. Calcular promedio
        double suma = 0;
        for (double v : valores) {
            suma += v;
        }
        double promedio = suma / n;

        // 4. Contar cuántos son mayores al promedio y construir la lista
        int mayores = 0;
        StringBuilder listaMayores = new StringBuilder("Valores mayores al promedio:\n");
        for (double v : valores) {
            if (v > promedio) {
                mayores++;
                listaMayores.append(v).append("\n");
            }
        }

        // 5. Mostrar resultados
        String mensaje = String.format(
                "Promedio: %.2f\nNúmero de valores mayores que el promedio: %d\n\n%s",
                promedio, mayores, listaMayores
        );
        JOptionPane.showMessageDialog(null, mensaje);
    }
}