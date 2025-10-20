package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
import java.util.*; import java.util.stream.*;
public class CU2_Constancia {
  public static void ejecutar(){
    System.out.println("\n== (2) Generar Constancia de alumno inscrito ==");
    String pref = Entradas.linea("Teclea prefijo de ID: ");
    List<Alumno> matches = Datos.ALUMNOS.stream().filter(s->s.getId().startsWith(pref)).collect(Collectors.toList());
    if(matches.isEmpty()){ System.out.println("Sin coincidencias."); return; }
    for(int i=0;i<matches.size();i++){ Alumno s = matches.get(i); System.out.printf("%d) %s - %s%n", i+1, s.getId(), s.getNombre()); }
    int op = Entradas.entero("Selecciona alumno: ", 1); if(op<1||op>matches.size()) { System.out.println("Opcion invalida."); return; }
    Alumno s = matches.get(op-1);
    System.out.println("-- Confirmacion --");
    System.out.printf("Semestre: %d%n", s.getSemestre());
    System.out.printf("Materias: %d%n", s.getMaterias());
    String gen = Entradas.linea("Generar Constancia (s/n): ");
    if(!gen.equalsIgnoreCase("s")) return;
    System.out.println("\n-- Constancia de Alumno Inscrito --");
    System.out.printf("ID: %s%nNombre: %s%nSemestre: %d%nMaterias: %d%nPrograma: %s%n", s.getId(), s.getNombre(), s.getSemestre(), s.getMaterias(), s.getPrograma());
  }
}