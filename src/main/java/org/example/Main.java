package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
//Creamos un menu para que se pueda seleccionar la opcion que el usuario quiera
            System.out.println("-------------------------------");
            System.out.println("1.Mostrar ciclistas");
            System.out.println("2.Insertar ciclista");
            System.out.println("3.Actualizar ciclista");
            System.out.println("4.Eliminar ciclistas");
            System.out.println("5.Salir");
            System.out.println("-------------------------------");
            opcion = sc.nextInt();
            //hacemos un switch con todas las opciones y sus metodos
            switch (opcion) {
                case 1:
                    MostrarCiclistas.mostrar();
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("Dime el nombre del ciclista: ");
                    String nombre = sc.nextLine();
                    System.out.println("Dime la nacionalidad del ciclista: ");
                    String nacionalidad = sc.nextLine();
                    System.out.println("Dime la edad del ciclista: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Dime el id del equipo del ciclista: ");
                    int id_equipo = sc.nextInt();
                    sc.nextLine();
                    InsertarCiclista.insertar(nombre, nacionalidad, edad, id_equipo);
                    break;
                case 3:
                    System.out.println("Dime el id del ciclista que quieres actualizar");
                    int idCiclista = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Dime la nueva edad del ciclista");
                    int edadActualizada = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Dime el nuevo id del equipo del ciclista");
                    int idEquipo = sc.nextInt();
                    sc.nextLine();

                    ActualizarCiclista.actualizar(idCiclista, edadActualizada, idEquipo);
                    break;
                case 4:
                    System.out.println("Dime el id del ciclista que quieres eliminar");
                    int idCiclistaEliminar = sc.nextInt();
                    EliminarCiclista.eliminar(idCiclistaEliminar);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while (opcion != 5);

    }
}