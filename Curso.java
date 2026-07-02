/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cp.integrador.escuela;
import java.util.ArrayList;
/**
 *
 * @author camper
 */
public class Curso {
    private String nombre;
    private Profesor profesor;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    
    public Curso(String pNombre){
        nombre = pNombre;
    }
    
    public void asignarProfesor(Profesor profesor){
        this.profesor = profesor;
    }
    
    public void agregarEstudiante(Estudiante estudiante){
        this.estudiantes.add(estudiante);
    }
    
    public void eliminarEstudiante(Estudiante estudiante){
        this.estudiantes.remove(estudiante);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }
    
    public double calcularPromedioGeneral(){
        double promedio = 0;
        
        for (Estudiante estudiante : estudiantes){
            promedio += estudiante.getBoletin().calcularPromedio();
        }
        
        return promedio / estudiantes.size();
    }
}
