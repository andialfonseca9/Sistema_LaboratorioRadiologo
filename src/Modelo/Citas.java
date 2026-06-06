
package Modelo;

import java.time.LocalDate;


public class Citas {
    private int id;
    private String nombre_paciente;
    private String tipo_identificacion;
    private String num_identificacion;
    private int costo;
    private String fecha;
    private String seguro;
    private String rutapdf;
    private String dcotor;
    private String origen;

    public Citas() {
    }

    public Citas(int id, String nombre_paciente, String tipo_identificacion, String num_identificacion, int costo, String fecha, String seguro, String rutapdf, String dcotor, String origen) {
        this.id = id;
        this.nombre_paciente = nombre_paciente;
        this.tipo_identificacion = tipo_identificacion;
        this.num_identificacion = num_identificacion;
        this.costo = costo;
        this.fecha = fecha;
        this.seguro = seguro;
        this.rutapdf = rutapdf;
        this.dcotor = dcotor;
        this.origen = origen;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getSeguro() {
        return seguro;
    }

    public void setSeguro(String seguro) {
        this.seguro = seguro;
    }

    public String getRutapdf() {
        return rutapdf;
    }

    public void setRutapdf(String rutapdf) {
        this.rutapdf = rutapdf;
    }

    public String getDcotor() {
        return dcotor;
    }

    public void setDcotor(String dcotor) {
        this.dcotor = dcotor;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

   
}
