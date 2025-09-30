package mx.edu.uttt.Arreglos;

import javax.swing.*;

public class OperacionesVectores {
    private double [] vector;
    private final int TAMANO = 5;

    public OperacionesVectores(){


        vector=new double[TAMANO];
//        this(new double[10]);

    }
//    public OperacionesVectores(int tamanio){
//        this.vector=new double[tamanio];
//    }

    public OperacionesVectores(double [] vector){
        this.vector=new double[vector.length];
        llenarVector(vector);

    }
    public void llenarVector (double [] vector){


        for (int i = 0; i < vector.length; i++) {
            this.vector[i]=vector[i];

        }

    }
    public void llenarVector(){
        int i=0;
        do {
            this.vector[i] = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Introduce el valor de la posicion [" + (i+1) + "]"));

        }while (i<this.vector.length);
    }
    public void imprimir(){
        this.toString();

    }

    public void sumarElementos(){
        double elemento= 0.0;
        for (int i = 0; i < vector.length; i++) {
            elemento+=vector[i];

        }return;
    }
    public double obtenerMaximoValor(){
        int i=0;
        double maximo = 0.0;
        while (i<this.vector.length){
            if(maximo<this.vector[i]){
                maximo=vector[i];
            }
            i++;
        }
        return maximo;


    }
    public double obtenerMinimoValor(){
        int i=0;
        double minimo = 0.0;
        while (i>this.vector.length){
            if(minimo>this.vector[i]){
                minimo=vector[i];
            }
            i++;
        }
        return minimo;

    }
    public void cambiarTamanioArreglo( int tamanio){
        if(vector.length>=tamanio) {
            double temp[] = new double[tamanio];
            for (int i = 0; i <= this.vector.length; i++) {
                temp[i] = vector[i];
            }
            temp = null;
            return;
        }
        System.out.println("No es posible ccrear un arreglo mas pequenio que el vector");

    }
    public void compararArreglos(double [] vector){

        boolean isEqual = true;
        if(this.vector.length!=vector.length) {
            isEqual = false;
        }else {
            for (int i = 0; i < this.vector.length && isEqual; i++) {
                if(vector[i] != this.vector[i]){
                    isEqual = false;
                }
            }
        }

    }
    public String toString() {
        String salida = "";
        for (double valor: this.vector){
            salida+="| " + valor + " |";
        }
        return salida;

    }
}
