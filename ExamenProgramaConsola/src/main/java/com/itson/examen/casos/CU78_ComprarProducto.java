package com.itson.examen.casos;
import com.itson.examen.modelo.*; import com.itson.examen.util.Entradas;
import java.util.*;
public class CU78_ComprarProducto {
  public static void ejecutar(){
    System.out.println("\n== (7,8) Comprar producto ==");
    Map<String,Integer> carrito = new LinkedHashMap<>();
    while(true){
      System.out.println("Productos:");
      for(Producto p: Datos.PRODUCTOS){ System.out.printf("- %s  %-18s $%.2f%n", p.getId(), p.getNombre(), p.getCosto()); }
      String id = Entradas.linea("ID producto (ENTER para pagar): ").trim();
      if(id.isEmpty()) break;
      Producto p = Datos.PRODUCTOS.stream().filter(x->x.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
      if(p==null){ System.out.println("No existe ese producto."); continue; }
      int qty = Entradas.entero("Cantidad: ", 1); if(qty<=0) qty=1; carrito.put(p.getId(), carrito.getOrDefault(p.getId(),0)+qty);
      System.out.println("-- Seleccionados --");
      double total=0; for(Map.Entry<String,Integer> e: carrito.entrySet()){
        Producto pr = Datos.PRODUCTOS.stream().filter(x->x.getId().equals(e.getKey())).findFirst().get();
        double sub = pr.getCosto()*e.getValue(); total+=sub; System.out.printf("%s x%d  $%.2f%n", pr.getNombre(), e.getValue(), sub);
      }
      System.out.printf("TOTAL: $%.2f%n", total);
    }
    if(carrito.isEmpty()){ System.out.println("Carrito vacio."); return; }
    String card = Entradas.linea("Numero de tarjeta: ");
    TarjetaInfo info = detectarTarjeta(card);
    System.out.println("\n-- Ticket de Pago --");
    double total=0; for(Map.Entry<String,Integer> e: carrito.entrySet()){
      Producto pr = Datos.PRODUCTOS.stream().filter(x->x.getId().equals(e.getKey())).findFirst().get();
      double sub = pr.getCosto()*e.getValue(); total+=sub; System.out.printf("%s x%d  $%.2f%n", pr.getNombre(), e.getValue(), sub);
    }
    System.out.printf("%nTOTAL: $%.2f%n", total);
    System.out.printf("Tarjeta: %s  Banco: %s  Ciudad: %s%n", info.getNumero(), info.getBanco(), info.getCiudad());
  }
  private static TarjetaInfo detectarTarjeta(String num){
    if(num==null) num=""; String t=num.replaceAll("\\s+","");
    String banco="Banco Generico", ciudad="Hermosillo";
    if(t.startsWith("4")) banco="VISA"; else if(t.startsWith("5")) banco="Mastercard"; else if(t.startsWith("3")) banco="American Express";
    String masked = t.length()<4? "****" : "**** **** **** "+t.substring(t.length()-4);
    return new TarjetaInfo(banco, ciudad, masked);
  }
}