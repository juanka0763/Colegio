/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author juank
 */

public class Profesor extends Persona {

    private String area;
    private float salarioPorHora;
    private int horasTrabajo;
    
    public Profesor(int identificacion, String nombre, String direccion, int telefono, int nacimiento,
                    String area, float salarioPorHora, int horasTrabajo) {
        super(identificacion, nombre, direccion, telefono, nacimiento);
        this.area = area;
        this.salarioPorHora = salarioPorHora;
        this.horasTrabajo = horasTrabajo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public float getSalarioPorHora() {
        return salarioPorHora;
    }

    public void setSalarioPorHora(float salarioPorHora) {
        this.salarioPorHora = salarioPorHora;
    }

    public int getHorasTrabajo() {
        return horasTrabajo;
    }

    public void setHorasTrabajo(int horasTrabajo) {
        this.horasTrabajo = horasTrabajo;
    }

    // Calculo del pago mensual
    public float calcularPagoMensual() {
        float pagoBase = salarioPorHora * horasTrabajo;
        float pagoTotal = pagoBase + (pagoBase * 0.20f); // +20% por preparación
        return pagoTotal;
    }

    // Calculo de prestaciones sociales
    public float calcularPrestaciones() {
        return calcularPagoMensual() * 0.17f;
    }

    @Override
    public String toString() {
        return "=== Profesor ===\n" + super.toString() +
               "\nÁrea: " + area +
               "\nSalario por hora: " + salarioPorHora +
               "\nHoras trabajadas: " + horasTrabajo +
               "\nPago mensual: " + calcularPagoMensual() +
               "\nPrestaciones sociales: " + calcularPrestaciones();
    }
}

