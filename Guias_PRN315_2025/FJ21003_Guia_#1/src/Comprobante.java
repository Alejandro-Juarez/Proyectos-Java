/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Melvin Alejandro Fabián Juárez FJ21003
 */
public class Comprobante {
     //Atributos
    private char tipo;
    private int numero;
    //Relacion entre clases
    private Fecha fecha;
    
    //Cosntructor vacio
    public Comprobante(){}
    
    //Costructor con parametros
    public Comprobante(char tipo, int numero, Fecha fecha){
    this.tipo=tipo;
    this.numero= numero;
    this.fecha=fecha;
    }
    
    //Metodos Get and Set
    public char getTipo() {
        return tipo;
    }

    public void setTipo(char val) {
        this.tipo = val;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int val) {
        this.numero = val;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public void setFecha(Fecha val) {
        this.fecha = val;
    }
}
