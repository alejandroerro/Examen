package com.itson.examen.modelo;
import java.util.*;
public class Datos {
  public static final List<Alumno> ALUMNOS = new ArrayList<Alumno>(){{
    add(new Alumno("253292","Christian Daniel Valencia Patron",5,6,"ISW"));
    add(new Alumno("252347","Alejandro Erro Gonzalez",6,5,"ISW"));
    add(new Alumno("252913","Ricardo Orduno Camacho",4,5,"ISW"));
    add(new Alumno("253170","Paul Candelario Seanez",3,5,"ISW"));
  }};
  public static final List<Taller> TALLERES = new ArrayList<Taller>(){{
    add(new Taller("W01","Docker para Devs","Ing. López","2025-10-25","09:00-12:00"));
    add(new Taller("W02","Testing con JUnit","M. García","2025-10-26","10:00-12:00"));
  }};
  public static final List<Medico> MEDICOS = new ArrayList<Medico>(){{
    add(new Medico("D01","Dr. Pérez","Cardiologia","C-12","Lun-Mie 9-12"));
    add(new Medico("D02","Dra. Ruiz","Dermatologia","B-03","Mar-Jue 10-13"));
  }};
  public static final List<Paciente> PACIENTES = new ArrayList<Paciente>(){{
    add(new Paciente("NSS001","Juan Torres",29,"IMSS"));
    add(new Paciente("NSS002","Maria Lopez",34,"IMSS"));
  }};
  public static final List<Producto> PRODUCTOS = new ArrayList<Producto>(){{
    add(new Producto("P001","Teclado Mecanico",899.00));
    add(new Producto("P002","Mouse Inalambrico",399.00));
    add(new Producto("P003","Audifonos Gamer",1199.00));
  }};
  public static final List<Cuenta> CUENTAS = new ArrayList<Cuenta>(){{
    add(new Cuenta("1234 5678 9012 3456","Juan Perez", 5200.00));
    add(new Cuenta("9876 5432 1098 7654","Maria Lopez", 2800.00));
  }};
  public static final List<ClienteLuz> CLIENTES_LUZ = new ArrayList<ClienteLuz>(){{
    add(new ClienteLuz("SERV-001","Casa Torres", 250.0, 2.6));
    add(new ClienteLuz("SERV-002","Depto Lopez", 180.5, 2.6));
    add(new ClienteLuz("SERV-101","Oficina Ruiz", 520.0, 3.0));
  }};
  public static final List<Curso> CURSOS = new ArrayList<Curso>(){{
    add(new Curso("C01","POO", 1800.00));
    add(new Curso("C02","Estructuras", 2100.00));
    add(new Curso("C03","Bases de Datos", 2000.00));
  }};
}