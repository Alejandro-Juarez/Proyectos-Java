/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Melvin Alejandro Fabián Juárez FJ21003
 */
public class Producto {
    //Atributos
    private int codigo;
    private String descripcion;
    private float precio;
    
     //Cosntructor vacio
    public Producto(){}
    
    //Costructor con parametros
     public Producto(int p_codigo, String p_descripcion, float p_precio) {
        setCodigo(p_codigo);
        setDescripcion(p_descripcion);
        setPrecio(p_precio);
    }
      
    //Metodos Get and Set
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int val) {
        this.codigo = val;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String val) {
        this.descripcion = val;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float val) {
        this.precio = val;
    }
}
