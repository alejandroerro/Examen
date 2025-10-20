package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
import java.util.*;
public class CU0_InscribirClases {
  public static void ejecutar(){
    System.out.println("\n== (0) Inscribirse en Clases ==");
    List<Curso> disponibles = new ArrayList<>(Datos.CURSOS);
    List<Curso> inscritos = new ArrayList<>();
    while(true){
      System.out.println("-- Cursos disponibles --");
      for(Curso c: disponibles) System.out.printf("%s  %-18s $%.2f%n", c.getId(), c.getNombre(), c.getCosto());
      System.out.println("-- Cursos inscritos --");
      double total=0; for(Curso c: inscritos){ System.out.printf("%s  %-18s $%.2f%n", c.getId(), c.getNombre(), c.getCosto()); total+=c.getCosto(); }
      System.out.printf("Total a pagar: $%.2f%n", total);
      String id = Entradas.linea("Selecciona curso por ID (ENTER para finalizar): ").trim();
      if(id.isEmpty()) break;
      Curso c = null; for(Curso x: disponibles){ if(x.getId().equalsIgnoreCase(id)){ c=x; break; } }
      if(c==null){ System.out.println("ID invalido."); continue; }
      disponibles.remove(c); inscritos.add(c); System.out.println("Agregado a inscritos.");
    }
    if(inscritos.isEmpty()){ System.out.println("No se inscribieron cursos."); return; }
    System.out.println("\n-- Ficha de pago --");
    double total=0; for(Curso c: inscritos){ System.out.printf("%-18s $%.2f%n", c.getNombre(), c.getCosto()); total+=c.getCosto(); }
    System.out.printf("TOTAL: $%.2f%n", total);
  }
}