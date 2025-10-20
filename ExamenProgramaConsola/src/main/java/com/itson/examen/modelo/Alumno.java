package com.itson.examen.modelo;
public class Alumno {
  private final String id; private final String nombre; private final int semestre; private final int materias; private final String programa;
  public Alumno(String id,String nombre,int semestre,int materias,String programa){ this.id=id; this.nombre=nombre; this.semestre=semestre; this.materias=materias; this.programa=programa; }
  public String getId(){return id;} public String getNombre(){return nombre;} public int getSemestre(){return semestre;} public int getMaterias(){return materias;} public String getPrograma(){return programa;}
}