package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
public class CU3_TallerISW {
  public static void ejecutar(){
    System.out.println("\n== (3) Inscribirse en Taller de Semana de ISW ==");
    for(int i=0;i<Datos.TALLERES.size();i++){ Taller t = Datos.TALLERES.get(i); System.out.printf("%d) %s%n", i+1, t.getNombre()); }
    int op = Entradas.entero("Selecciona taller: ", 1);
    if(op<1||op>Datos.TALLERES.size()){ System.out.println("Opcion invalida."); return; }
    Taller t = Datos.TALLERES.get(op-1);
    System.out.println("-- Detalles --");
    System.out.printf("Nombre: %s%nInstructor: %s%nFecha: %s%nHorario: %s%n", t.getNombre(), t.getInstructor(), t.getFecha(), t.getHorario());
    String id = Entradas.linea("ID del alumno: ");
    Alumno s = Datos.ALUMNOS.stream().filter(st->st.getId().equals(id)).findFirst().orElse(null);
    if(s==null){ System.out.println("Alumno no encontrado."); return; }
    System.out.println("-- Datos del alumno --");
    System.out.printf("ID: %s  Nombre: %s  Semestre: %d  Programa: %s%n", s.getId(), s.getNombre(), s.getSemestre(), s.getPrograma());
    String conf = Entradas.linea("Confirmar inscripcion (s/n): ");
    if(!conf.equalsIgnoreCase("s")) return;
    System.out.println("\n-- Ticket de Inscripcion --");
    System.out.printf("Alumno: %s (%s)%n", s.getNombre(), s.getId());
    System.out.printf("Taller: %s  Instructor: %s%n", t.getNombre(), t.getInstructor());
    System.out.printf("Fecha/Horario: %s %s%n", t.getFecha(), t.getHorario());
  }
}