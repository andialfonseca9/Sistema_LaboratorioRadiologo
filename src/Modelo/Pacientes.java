
package Modelo;

import java.time.LocalDate;


public class Pacientes {
    private String tipo_identificacion;
    private String num_identificacion;
    private String nombre_paciente;
    private String sexo;
    private LocalDate fecha;
    private int edad;
    private String seguro;
    private String telefono;
    private String direccion;

    public Pacientes() {
    }

    public Pacientes(String tipo_identificacion, String num_identificacion, String nombre_paciente, String sexo, LocalDate fecha, int edad, String seguro, String telefono, String direccion) {
        this.tipo_identificacion = tipo_identificacion;
        this.num_identificacion = num_identificacion;
        this.nombre_paciente = nombre_paciente;
        this.sexo = sexo;
        this.fecha = fecha;
        this.edad = edad;
        this.seguro = seguro;
        this.telefono = telefono;
        this.direccion = direccion;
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

    public String getNombre_paciente() {
        return nombre_paciente;
    }

    public void setNombre_paciente(String nombre_paciente) {
        this.nombre_paciente = nombre_paciente;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSeguro() {
        return seguro;
    }

    public void setSeguro(String seguro) {
        this.seguro = seguro;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

   
}
