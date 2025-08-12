/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Melvin Alejandro Fabián Juárez FJ21003
 */
public class Fecha {
    // Atributos privados que representan una fecha
    private int dia;
    private int mes;
    private int anyo;

    // Constructor vacío
    public Fecha() {
        // No hace nada, solo permite crear un objeto sin asignar valores iniciales
    }

    // Constructor con parámetros para inicializar la fecha al crear el objeto
    public Fecha(int p_dia, int p_mes, int p_anyo) {
        setDia(p_dia);   // Asigna el día usando el método setDia 
        setMes(p_mes);   // Asigna el mes usando el método setMes
        setAnyo(p_anyo); // Asigna el año usando el método setAnyo
    }

    // Método para obtener el valor actual del atributo 'dia'
    public int getDia() {
        return dia;
    }

    // Método para establecer el valor de 'dia', con validación básica (1 a 31)
    public void setDia(int val) {
        if (val >= 1 && val <= 31) {
            this.dia = val; // Si el valor es válido, se asigna al atributo
        } else {
            System.out.println("Error al ingresar el día"); // Si no, se muestra un mensaje de error
        }
    }

    // Método para obtener el valor actual del atributo 'mes'
    public int getMes() {
        return mes;
    }

    // Método para establecer el valor de 'mes', con validación (1 a 12)
    public void setMes(int val) {
        if (val >= 1 && val <= 12) {
            this.mes = val; // Si es válido, se guarda
        } else {
            System.out.println("Error al ingresar el mes"); // Si no, error
        }
    }

    // Método para obtener el valor actual del atributo 'anyo'
    public int getAnyo() {
        return anyo;
    }

    // Método para establecer el valor de 'anyo', solo permite años mayores a 2000
    public void setAnyo(int val) {
        if (val > 2000) {
            this.anyo = val; // Año válido
        } else {
            System.out.println("Error al ingresar el año"); // Año inválido
        }
    }
}
