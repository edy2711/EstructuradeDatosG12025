package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestProducto {
    public static void main(String[] args) {
        iniciar();
        //Realizar un programa que calcule el promedio de n valores almacenados en  un vector.
        // determinar cuantos son mayores que el promedio, imprimir el promedio
        //El numero de datos mayores que el promedio y una lista de valores mayores que el promedio

    }

    public static void iniciar(){
        int tamanio =Integer.parseInt(JOptionPane.showInputDialog("Intrdicuce el numero de productos:"));
        ProductosVector pv=  new ProductosVector(tamanio);
        String opcion = "";
        boolean sentinel = true;
        do {
            opcion=JOptionPane.showInputDialog(menu ());

            switch (opcion){
                case "1":
                    if (!pv.estalleno())
                    pv.LlenarArreglo(llenarProducto());
                    else
                        JOptionPane.showMessageDialog(null,"El vector esta lleno");
                    break;
                case "2":
                    JOptionPane.showMessageDialog(null,pv.imprimir());

                    break;
                case "3":
                    JOptionPane.showMessageDialog(null,"Seleccionar producto a eliminar");
                    pv.borrarp(vaciarProducto()
                    );
                case "4":
                    pv.buscar(buscarpro());

                    break;

                case "5":
                    JOptionPane.showMessageDialog(null,"Modifique el producto de su eleccion");
                    String nombreActual = JOptionPane.showInputDialog("Introduce el nombre del producto a modificar");
                    String nuevoNombre = JOptionPane.showInputDialog("Introduce el nuevo nombre (deja vacío si no quieres cambiarlo)");
                    String precioStr = JOptionPane.showInputDialog("Introduce el nuevo precio (deja vacío si no quieres cambiarlo)");
                    String existenciaStr = JOptionPane.showInputDialog("Introduce la nueva existencia (deja vacío si no quieres cambiarlo)");

                    Double nuevoPrecio = null;
                    Integer nuevaExistencia = null;

                    if (!precioStr.isBlank()) {
                        nuevoPrecio = Double.parseDouble(precioStr);
                    }
                    if (!existenciaStr.isBlank()) {
                        nuevaExistencia = Integer.parseInt(existenciaStr);
                    }

                    boolean modificado = pv.modificarProducto(nombreActual,
                            nuevoNombre.isBlank() ? null : nuevoNombre,
                            nuevoPrecio,
                            nuevaExistencia);

                    if (modificado) {
                        JOptionPane.showMessageDialog(null, "Producto modificado con éxito");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró el producto");
                    }
                    break;

                case "6":
                    sentinel=false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null,"Tonoto");
            }
        }while (sentinel);

    }

    public static String menu(){
        return "Menu Principal \n 1)Agregar productos\n " +
                "2)Imprimir Productos\n" +
                "3)Eliminar\n" +
                "4)Buscar\n" +
                "5)Modificar\n" +
                "6)Salir\n Elegir Opcion:";
    }

    public static productos llenarProducto(){
        //Crea el objeto de producto
        productos producto = new productos();
        //Solicitar valores de variables de instancia
        String nombre =JOptionPane.showInputDialog("Introduce el nombre del producto");
        int existencia = Integer.parseInt(JOptionPane.showInputDialog("Introduce existencia"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Introduce el precio"));
        //Asignan los valores a las variables de instancia del
        //objeto producto
        producto.setNombre(nombre);
        producto.setExistencia(existencia);
        producto.setPrecio(precio);
        return producto;
    }
    public static String vaciarProducto(){
        String nombreborrar = JOptionPane.showInputDialog("Introduce el nombre del producto a borrar");

        return nombreborrar;
    }
    public static String buscarpro(){
        String nombrebuscar = JOptionPane.showInputDialog("Introduce el nombre del producto");
        return nombrebuscar;
    }
}