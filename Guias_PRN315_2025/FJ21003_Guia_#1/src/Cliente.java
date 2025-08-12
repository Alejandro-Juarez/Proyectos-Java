/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Melvin Alejandro Fabián Juárez FJ21003
 */
public class Cliente {
     //Atributos
    private int codigo;
    private String razonSocial;
    
     //Cosntructor vacio
    public Cliente (){}
    
    //Costructor con parametros
    public Cliente(int codigo, String razonSocial) {
        this.codigo = codigo;
        this.razonSocial = razonSocial;
    }   
    //Metodos Get and Set
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int val) {
        this.codigo = val;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String val) {
        this.razonSocial = val;
    }
}
