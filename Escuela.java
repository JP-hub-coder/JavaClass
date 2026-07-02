/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cp.integrador.escuela;

import java.util.ArrayList;

/**
 *
 * @author camper
 */
public class Escuela {

    private String nombre;
    private ArrayList<Curso> cursos = new ArrayList<>();
    
    public Escuela(String pNombre){
        nombre = pNombre;
    }
    
    public void agregarCurso(Curso curso){
        cursos.add(curso);
    }
    
    public void elminarCurso(Curso curso){
        cursos.remove(curso);
    }
    
    public Curso buscarCurso(String nombre){
        if (cursos.contains(nombre)){
            return buscarCurso(nombre);
        }else{
            return null;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }
}
