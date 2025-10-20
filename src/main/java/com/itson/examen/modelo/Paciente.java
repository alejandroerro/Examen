package com.itson.examen.modelo;
public class Paciente {
  private final String nss; private final String nombre; private final int edad; private final String programa;
  public Paciente(String nss,String nombre,int edad,String programa){ this.nss=nss; this.nombre=nombre; this.edad=edad; this.programa=programa; }
  public String getNss(){return nss;} public String getNombre(){return nombre;} public int getEdad(){return edad;} public String getPrograma(){return programa;}
}