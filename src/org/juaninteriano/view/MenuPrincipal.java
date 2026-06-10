package org.juaninteriano.view;

import java.util.Scanner;
import org.juaninteriano.controller.CalculoController;
import org.juaninteriano.controller.CadenaController;
import org.juaninteriano.controller.LogicaController;

public class MenuPrincipal {

    Scanner leer = new Scanner(System.in);

    public void iniciarSistema() {

        int opcion;

        do {

            System.out.println("\n===== SIPRO-LOG =====");
            System.out.println("1. Operaciones Matematicas");
            System.out.println("2. Manipulacion de Cadenas");
            System.out.println("3. Logica y Booleanos");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            opcion = Integer.parseInt(leer.nextLine());

            switch (opcion) {

                case 1:
                    new CalculoController().menu();
                    break;

                case 2:
                    new CadenaController().menu();
                    break;

                case 3:
                    new LogicaController().menu();
                    break;

                case 4:
                    System.out.println("Hasta luego");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 4);

    }
}