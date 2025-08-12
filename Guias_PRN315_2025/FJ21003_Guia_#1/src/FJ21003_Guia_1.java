/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author RYZEN
 */
public class FJ21003_Guia_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Creacion de objetos de tipo fecha
        Fecha f1 = new Fecha(1, 12, 2025);

        //Creacion de objetos de tipo productos        
        Producto p1 = new Producto(30, "Computadora", 900.50f);
        Producto p2 = new Producto(50, "Tablet", 700.75f);

        //Creacion de objetos de tipo Cliente
        Cliente c1 = new Cliente(88, "Alejandro");

        //Creamos una Factura con sus datos
        Factura factura1 = new Factura('F', 1, f1, c1);

        //Agregamos los productos a la factura1
        factura1.agregarProducto(p1);
        factura1.agregarProducto(p2);
        
        //Mostramos la factura en pantalla
        factura1.mostrarFactura();
    }
    
}
