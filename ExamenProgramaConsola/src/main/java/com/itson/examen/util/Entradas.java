package com.itson.examen.util;
import java.util.Scanner;
public class Entradas {
  private static final Scanner SC = new Scanner(System.in, "UTF-8");
  public static String linea(String prompt){ System.out.print(prompt); return SC.nextLine(); }
  public static int entero(String prompt, int def){ try{ return Integer.parseInt(linea(prompt).trim()); }catch(Exception e){ return def; } }
  public static double decimal(String prompt, double def){ try{ return Double.parseDouble(linea(prompt).trim()); }catch(Exception e){ return def; } }
}
