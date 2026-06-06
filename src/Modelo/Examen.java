
package Modelo;


public class Examen {
    private int id_examen;
    private String categoria;
    private String nombre;
    private int costo;

    public Examen() {
    }

    public Examen(int id_examen, String categoria, String nombre, int costo) {
        this.id_examen = id_examen;
        this.categoria = categoria;
        this.nombre = nombre;
        this.costo = costo;
    }

    public int getId_examen() {
        return id_examen;
    }

    public void setId_examen(int id_examen) {
        this.id_examen = id_examen;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }
    
    
    
}
