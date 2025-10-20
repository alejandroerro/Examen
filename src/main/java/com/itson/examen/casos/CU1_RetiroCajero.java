package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
import java.util.*;
public class CU1_RetiroCajero {
  public static void ejecutar(){
    System.out.println("\n== (1) Retirar Efectivo ==");
    String cuenta = Entradas.linea("Cuenta (simular): ");
    Optional<Cuenta> acc = Datos.CUENTAS.stream().filter(a->a.getCuenta().replaceAll("\\s+","").endsWith(cuenta.replaceAll("\\s+","")) || a.getCuenta().equals(cuenta)).findFirst();
    if(!acc.isPresent()){ System.out.println("Cuenta no encontrada."); return; }
    Cuenta a = acc.get();
    int[] montos = {200,400,600,800,1000,1200,1400,1600,1800,2000};
    System.out.println("Montos disponibles (x200):");
    for(int i=0;i<montos.length;i++) System.out.printf("%d) $%d%n", i+1, montos[i]);
    int op = Entradas.entero("Selecciona opcion: ", 1); if(op<1||op>montos.length){ System.out.println("Opcion invalida."); return; }
    double retiro = montos[op-1]; double comision = Math.max(10.0, retiro*0.01);
    double finalMonto = a.getMonto() - retiro - comision;
    System.out.println("\n-- Estado de cuenta (previo) --");
    System.out.printf("Nombre: %s%n", a.getNombre());
    System.out.printf("Monto actual: $%.2f%n", a.getMonto());
    System.out.printf("Cantidad a retirar: $%.2f%n", retiro);
    System.out.printf("Comision: $%.2f%n", comision);
    System.out.printf("Monto final si retira: $%.2f%n", finalMonto);
    String conf = Entradas.linea("Confirmar 'retirar efectivo' (s/n): ");
    if(!conf.equalsIgnoreCase("s")){ System.out.println("Operacion cancelada."); return; }
    if(finalMonto < 0){ System.out.println("Fondos insuficientes."); return; }
    a.setMonto(finalMonto);
    System.out.println("\n-- Recibo de Retiro --");
    System.out.printf("Cuenta **** **** **** %s%n", a.ultimos4());
    System.out.printf("Nombre: %s%n", a.getNombre());
    System.out.printf("Cantidad retirada: $%.2f%n", retiro);
    System.out.printf("Comision cobrada: $%.2f%n", comision);
  }
}