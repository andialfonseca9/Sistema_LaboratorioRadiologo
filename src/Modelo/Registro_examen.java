
package Modelo;

public class Registro_examen {
    private String nombre_examen;
    private String hallazgo;
    private String rango;

    public Registro_examen() {
    }

    public Registro_examen(String nombre_examen, String hallazgo, String rango) {
        this.nombre_examen = nombre_examen;
        this.hallazgo = hallazgo;
        this.rango = rango;
    }

    public String getNombre_examen() {
        return nombre_examen;
    }

    public void setNombre_examen(String nombre_examen) {
        this.nombre_examen = nombre_examen;
    }

    public String getHallazgo() {
        return hallazgo;
    }

    public void setHallazgo(String hallazgo) {
        this.hallazgo = hallazgo;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }
    
    
}
