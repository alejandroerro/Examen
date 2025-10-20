package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
import java.util.*; import java.util.stream.*;
public class CU4_PagarLuz {
  public static void ejecutar(){
    System.out.println("\n== (4) Pagar servicio de Luz ==");
    String pref = Entradas.linea("Prefijo Numero de Servicio: ");
    List<ClienteLuz> list = Datos.CLIENTES_LUZ.stream().filter(c->c.getServicio().startsWith(pref)).collect(Collectors.toList());
    if(list.isEmpty()){ System.out.println("Sin coincidencias."); return; }
    for(int i=0;i<list.size();i++){ ClienteLuz c = list.get(i); System.out.printf("%d) %s - %s%n", i+1, c.getServicio(), c.getNombre()); }
    int op = Entradas.entero("Selecciona cliente: ", 1); if(op<1||op>list.size()) { System.out.println("Opcion invalida."); return; }
    ClienteLuz c = list.get(op-1);
    System.out.println("-- Datos de consumo --");
    System.out.printf("kWh: %.2f  Tarifa: $%.2f/kWh  Total: $%.2f%n", c.getKwh(), c.getTarifa(), c.total());
    String card = Entradas.linea("Numero de tarjeta: ");
    TarjetaInfo info = detectarTarjeta(card);
    System.out.println("\n-- Recibo de pago --");
    System.out.printf("Servicio: %s  Cliente: %s%n", c.getServicio(), c.getNombre());
    System.out.printf("Total pagado: $%.2f%n", c.total());
    System.out.printf("Tarjeta: %s (%s, %s)%n", info.getNumero(), info.getBanco(), info.getCiudad());
  }
  private static TarjetaInfo detectarTarjeta(String num){
    if(num==null) num=""; String t=num.replaceAll("\\s+","");
    String banco="Banco Generico", ciudad="Hermosillo";
    if(t.startsWith("4")) banco="VISA"; else if(t.startsWith("5")) banco="Mastercard"; else if(t.startsWith("3")) banco="American Express";
    String masked = t.length()<4? "****" : "**** **** **** "+t.substring(t.length()-4);
    return new TarjetaInfo(banco, ciudad, masked);
  }
}