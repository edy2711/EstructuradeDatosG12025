package mx.edu.uttt.ejercicios;

public class testpromedio {
    private double[] valores;
    private int indice;

    public testpromedio(int tamanio) {
        if (tamanio <= 0) tamanio = 5;
        this.valores = new double[tamanio];
        this.indice = 0;
    }

    public boolean estaLleno() {
        return indice >= valores.length;
    }

    public void agregarValor(double valor) {
        if (estaLleno()) return;
        valores[indice++] = valor;
    }

    public String imprimir() {
        if (indice == 0) return "No hay valores almacenados";
        StringBuilder sb = new StringBuilder("Valores almacenados:\n");
        for (int i = 0; i < indice; i++) {
            sb.append(String.format("%d) %.2f\n", i + 1, valores[i]));
        }
        return sb.toString();
    }

    public String mayoresQuePromedio() {
        if (indice == 0) return "No hay valores";
        double suma = 0;
        for (int i = 0; i < indice; i++) suma += valores[i];
        double promedio = suma / indice;
        int cont = 0;
        StringBuilder lista = new StringBuilder();
        for (int i = 0; i < indice; i++) {
            if (valores[i] > promedio) {
                cont++;
                lista.append(valores[i]).append("\n");
            }
        }
        return String.format("Promedio: %.2f\nMayores que el promedio: %d\n\n%s",
                promedio, cont, lista);
    }
}