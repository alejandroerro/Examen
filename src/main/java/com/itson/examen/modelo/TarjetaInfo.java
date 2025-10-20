package com.itson.examen.modelo;
public class TarjetaInfo {
  private final String banco; private final String ciudad; private final String numero;
  public TarjetaInfo(String banco,String ciudad,String numero){ this.banco=banco; this.ciudad=ciudad; this.numero=numero; }
  public String getBanco(){return banco;} public String getCiudad(){return ciudad;} public String getNumero(){return numero;}
}