package com.itson.examen.modelo;
public class Cuenta {
  private final String cuenta; private final String nombre; private double monto;
  public Cuenta(String cuenta,String nombre,double monto){ this.cuenta=cuenta; this.nombre=nombre; this.monto=monto; }
  public String getCuenta(){return cuenta;} public String getNombre(){return nombre;} public double getMonto(){return monto;} public void setMonto(double m){ this.monto=m; }
  public String ultimos4(){ String c=cuenta.replaceAll("\\s+",""); if(c.length()<4) return c; return c.substring(c.length()-4); }
}