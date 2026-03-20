package es.etg.prog.pokedex.view;

import java.util.Scanner;

public class PokedexView {
    private Scanner sc = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("Menu");
        System.out.println("1. Salir");
        
    }

    public String leerString() {
        System.out.println("A continuacion introduce una palabra:");
        String leer = sc.nextLine();
        return leer;
    }

    public int leerEntero() {
        System.out.println("introduce el valor deseado:");
        int valor = sc.nextInt();
        return valor;
    }

}


