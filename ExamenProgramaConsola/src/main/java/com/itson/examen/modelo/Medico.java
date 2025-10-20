package com.itson.examen.modelo;
public class Medico {
  private final String id; private final String nombre; private final String especialidad; private final String consultorio; private final String horario;
  public Medico(String id,String nombre,String especialidad,String consultorio,String horario){ this.id=id; this.nombre=nombre; this.especialidad=especialidad; this.consultorio=consultorio; this.horario=horario; }
  public String getId(){return id;} public String getNombre(){return nombre;} public String getEspecialidad(){return especialidad;} public String getConsultorio(){return consultorio;} public String getHorario(){return horario;}
}