/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Vista;

/**
 *
 * @author juank
 */
import javax.swing.JOptionPane;
import Modelo.*;
import java.util.ArrayList;

public class Colegio {

    public static void main(String[] args) {

        ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();
        ArrayList<Profesor> listaProfesores = new ArrayList<>();
        int opcion;

        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog("""
                        === MENÚ ===
                        1. Registrar Estudiante
                        2. Registrar Profesor
                        3. Listar Estudiantes
                        4. Consultar salario de Profesores
                        5. Salir
                        """));

                switch (opcion) {

                    case 1 -> {
                        // Registrar estudiante
                        int nacimiento = 0;
                        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese identificación del estudiante:"));
                        String nombre = JOptionPane.showInputDialog("Ingrese nombre del estudiante:");
                        String direccion = JOptionPane.showInputDialog("Ingrese dirección:");
                        int telefono = Integer.parseInt(JOptionPane.showInputDialog("Ingrese teléfono:"));
                        do {
                        nacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad:"));
                        if (nacimiento<=0){JOptionPane.showMessageDialog(null,"Edad no valida:");}
                        }while (nacimiento<=0);

                        Estudiante e = new Estudiante(id, nombre, direccion, telefono, nacimiento);
                        listaEstudiantes.add(e);

                        JOptionPane.showMessageDialog(null, "Estudiante registrado correctamente.");
                    }

                    case 2 -> {
                        // Registrar profesor
                        int nacimiento =0;
                        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese identificación del profesor:"));
                        String nombre = JOptionPane.showInputDialog("Ingrese nombre del profesor:");
                        String direccion = JOptionPane.showInputDialog("Ingrese dirección:");
                        int telefono = Integer.parseInt(JOptionPane.showInputDialog("Ingrese teléfono:"));
                        
                        do {
                        nacimiento = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad:"));
                        
                        if (nacimiento<18){JOptionPane.showMessageDialog(null,"Edad no valida:");}
                        }while (nacimiento<18);
                        
                        String area = JOptionPane.showInputDialog("Ingrese área de enseñanza:");
                        float salarioHora = Float.parseFloat(JOptionPane.showInputDialog("Ingrese salario por hora:"));
                        int horas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese horas trabajadas en el mes:"));

                        Profesor p = new Profesor(id, nombre, direccion, telefono, nacimiento, area, salarioHora, horas);
                        listaProfesores.add(p);

                        JOptionPane.showMessageDialog(null, "Profesor registrado correctamente.");
                    }

                    case 3 -> {
                        // Listar estudiantes
                        if (listaEstudiantes.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No hay estudiantes registrados.");
                        } else {
                            StringBuilder info = new StringBuilder("=== LISTADO DE Estudiantes ===\n");
                            for (Estudiante estudiante : listaEstudiantes) {
                                info.append("\n")
                                    .append("Nombre: ").append(estudiante.getNombre())
                                    .append("\nID: ").append(estudiante.getIdentificacion())
                                    .append("\nDireccion: ").append(estudiante.getDireccion())
                                    .append("\nTelefono: ").append(estudiante.getTelefono())
                                    .append("\nEdad: ").append(estudiante.getNacimiento())
                                    .append("\n----------------------\n");
                            }
                            JOptionPane.showMessageDialog(null, info.toString());
                        }
                    }
                    case 4 -> {
                        // Listar profesores
                        if (listaProfesores.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No hay profesores registrados.");
                        } else {
                            StringBuilder info = new StringBuilder("=== LISTADO DE PROFESORES ===\n");
                            for (Profesor prof : listaProfesores) {
                                info.append("\n")
                                    .append("Nombre: ").append(prof.getNombre())
                                    .append("\nID: ").append(prof.getIdentificacion())
                                    .append("\nDireccion: ").append(prof.getDireccion())
                                    .append("\nTelefono: ").append(prof.getTelefono())
                                    .append("\nEdad: ").append(prof.getNacimiento())
                                    .append("\nÁrea: ").append(prof.getArea())
                                    .append("\nPago mensual: ").append(prof.calcularPagoMensual())
                                    .append("\nPrestaciones: ").append(prof.calcularPrestaciones())
                                    .append("\n----------------------\n");
                            }
                            JOptionPane.showMessageDialog(null, info.toString());
                        }
                    }

                    case 5 -> {
                        JOptionPane.showMessageDialog(null, " Saliendo del sistema. ¡Hasta pronto!");
                    }

                    default -> JOptionPane.showMessageDialog(null, "Opción no válida. Intente nuevamente.");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada no válida. Intente de nuevo.");
                opcion = 0;
            }

        } while (opcion != 5);
    }
}

