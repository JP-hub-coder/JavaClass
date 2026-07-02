/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cp.integrador.escuela;

/**
 *
 * @author camper
 */
public class Estudiante {
    private String nombre;
    private int edad;
    private Boletin boletin;
    
    public Estudiante(String pNombre, int pEdad, double nota1, double nota2){
        nombre = pNombre;
        edad = pEdad;
        boletin.actualizarNotas(nota1, nota2);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Boletin getBoletin() {
        return boletin;
    }
    
    public double obtenerNotaFinal(){
        return boletin.getNotaFinal();
    }
    
    public boolean estaAprobado(double notaMinima){
        
        if (obtenerNotaFinal()< notaMinima) {
            return false;
        }else{
            return true;
        }
    }
}
