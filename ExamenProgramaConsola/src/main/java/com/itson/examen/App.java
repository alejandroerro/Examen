package com.itson.examen;
import com.itson.examen.util.Entradas;
import com.itson.examen.casos.*;
public class App {
  public static void main(String[] args){
    System.out.println("Examen_1_252347 — Programa en consola (TODOS los casos, clases en ESPAÑOL)");
    while(true){
      System.out.println("\nMenu principal:");
      System.out.println("1) Retirar Efectivo");
      System.out.println("2) Generar Constancia de alumno inscrito");
      System.out.println("3) Inscribirse en Taller de Semana de ISW");
      System.out.println("4) Pagar servicio de Luz");
      System.out.println("5) Registrar cita medica (NSS)");
      System.out.println("7) Comprar producto");
      System.out.println("0) Inscribirse en Clases");
      System.out.println("9) Salir");
      int op = Entradas.entero("Opcion: ", -1);
      switch(op){
        case 1: CU1_RetiroCajero.ejecutar(); break;
        case 2: CU2_Constancia.ejecutar(); break;
        case 3: CU3_TallerISW.ejecutar(); break;
        case 4: CU4_PagarLuz.ejecutar(); break;
        case 5: CU56_CitaMedica.ejecutar(); break;
        case 7: CU78_ComprarProducto.ejecutar(); break;
        case 0: CU0_InscribirClases.ejecutar(); break;
        case 9: System.out.println("Fin."); return;
        default: System.out.println("Opcion invalida.");
      }
    }
  }
}