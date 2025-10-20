package com.itson.examen.modelo;
public class Taller {
  private final String id; private final String nombre; private final String instructor; private final String fecha; private final String horario;
  public Taller(String id,String nombre,String instructor,String fecha,String horario){ this.id=id; this.nombre=nombre; this.instructor=instructor; this.fecha=fecha; this.horario=horario; }
  public String getId(){return id;} public String getNombre(){return nombre;} public String getInstructor(){return instructor;} public String getFecha(){return fecha;} public String getHorario(){return horario;}
}