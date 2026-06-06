
package Modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Resultado {
    private int id_exam;
    private String nombre_paciente;
    private String tipo_identificacion;
    private String num_identificacion;
    private String examen;
   
    private double costxexamen;
    private String fecha_coleccion;
    private String fecha_validacion;
    private String doctor;
    private String origen;

    public Resultado() {
    }

    public Resultado(int id_exam, String nombre_paciente, String tipo_identificacion, String num_identificacion, String examen, double costxexamen, String fecha_coleccion, String fecha_validacion, String doctor, String origen) {
        this.id_exam = id_exam;
        this.nombre_paciente = nombre_paciente;
        this.tipo_identificacion = tipo_identificacion;
        this.num_identificacion = num_identificacion;
        this.examen = examen;
        this.costxexamen = costxexamen;
        this.fecha_coleccion = fecha_coleccion;
        this.fecha_validacion = fecha_validacion;
        this.doctor = doctor;
        this.origen = origen;
    }

    public int getId_exam() {
        return id_exam;
    }

    public void setId_exam(int id_exam) {
        this.id_exam = id_exam;
    }

    public String getNombre_paciente() {
        return nombre_paciente;
    }

    public void setNombre_paciente(String nombre_paciente) {
        this.nombre_paciente = nombre_paciente;
    }

    public String getTipo_identificacion() {
        return tipo_identificacion;
    }

    public void setTipo_identificacion(String tipo_identificacion) {
        this.tipo_identificacion = tipo_identificacion;
    }

    public String getNum_identificacion() {
        return num_identificacion;
    }

    public void setNum_identificacion(String num_identificacion) {
        this.num_identificacion = num_identificacion;
    }

    public String getExamen() {
        return examen;
    }

    public void setExamen(String examen) {
        this.examen = examen;
    }

    public double getCostxexamen() {
        return costxexamen;
    }

    public void setCostxexamen(double costxexamen) {
        this.costxexamen = costxexamen;
    }

    public String getFecha_coleccion() {
        return fecha_coleccion;
    }

    public void setFecha_coleccion(String fecha_coleccion) {
        this.fecha_coleccion = fecha_coleccion;
    }

    public String getFecha_validacion() {
        return fecha_validacion;
    }

    public void setFecha_validacion(String fecha_validacion) {
        this.fecha_validacion = fecha_validacion;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

   
    
}
