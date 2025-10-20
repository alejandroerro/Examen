package com.itson.examen.modelo;
public class ClienteLuz {
  private final String servicio; private final String nombre; private final double kwh; private final double tarifa;
  public ClienteLuz(String servicio,String nombre,double kwh,double tarifa){ this.servicio=servicio; this.nombre=nombre; this.kwh=kwh; this.tarifa=tarifa; }
  public String getServicio(){return servicio;} public String getNombre(){return nombre;} public double getKwh(){return kwh;} public double getTarifa(){return tarifa;}
  public double total(){ return kwh * tarifa; }
}