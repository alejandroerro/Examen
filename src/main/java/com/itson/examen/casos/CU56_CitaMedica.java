package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
public class CU56_CitaMedica {
  public static void ejecutar(){
    System.out.println("\n== (5,6) Registrar cita medica ==");
    String nss = Entradas.linea("Numero de Seguridad Social: ");
    Paciente p = Datos.PACIENTES.stream().filter(x->x.getNss().equalsIgnoreCase(nss)).findFirst().orElse(null);
    if(p==null){ System.out.println("Paciente no encontrado."); return; }
    System.out.printf("Paciente: %s  Edad: %d  Programa: %s%n", p.getNombre(), p.getEdad(), p.getPrograma());
    for(int i=0;i<Datos.MEDICOS.size();i++){ Medico d = Datos.MEDICOS.get(i); System.out.printf("%d) %s (%s)%n", i+1, d.getNombre(), d.getEspecialidad()); }
    int op = Entradas.entero("Selecciona medico: ", 1);
    if(op<1||op>Datos.MEDICOS.size()){ System.out.println("Opcion invalida."); return; }
    Medico d = Datos.MEDICOS.get(op-1);
    System.out.println("-- Datos del medico --");
    System.out.printf("Nombre: %s  Especialidad: %s  Consultorio: %s  Horario: %s%n", d.getNombre(), d.getEspecialidad(), d.getConsultorio(), d.getHorario());
    String fecha = Entradas.linea("Fecha de cita (YYYY-MM-DD): ");
    String hora = Entradas.linea("Hora (HH:MM): ");
    System.out.println("\n-- Datos de la Cita --");
    System.out.printf("Paciente: %s (%s)%n", p.getNombre(), p.getNss());
    System.out.printf("Medico: %s (%s)  Consultorio: %s%n", d.getNombre(), d.getEspecialidad(), d.getConsultorio());
    System.out.printf("Fecha/Hora: %s %s%n", fecha, hora);
  }
}