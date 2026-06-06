
package Modelo;

public class Hallazgos_resultados {
    private int id_hallazgo;
    private int id_exam;
    private String categoria;
    private String hallazgo;
    private String resultado;
    private String rango;
    private String examen;

    public Hallazgos_resultados() {
    }

    public Hallazgos_resultados(int id_hallazgo, int id_exam, String categoria, String hallazgo, String resultado, String rango, String examen) {
        this.id_hallazgo = id_hallazgo;
        this.id_exam = id_exam;
        this.categoria = categoria;
        this.hallazgo = hallazgo;
        this.resultado = resultado;
        this.rango = rango;
        this.examen = examen;
    }

    public int getId_hallazgo() {
        return id_hallazgo;
    }

    public void setId_hallazgo(int id_hallazgo) {
        this.id_hallazgo = id_hallazgo;
    }

    public int getId_exam() {
        return id_exam;
    }

    public void setId_exam(int id_exam) {
        this.id_exam = id_exam;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getHallazgo() {
        return hallazgo;
    }

    public void setHallazgo(String hallazgo) {
        this.hallazgo = hallazgo;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public String getExamen() {
        return examen;
    }

    public void setExamen(String examen) {
        this.examen = examen;
    }
   
}
