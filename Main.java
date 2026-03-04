package biblioteca;

import biblioteca.menu.GestorBiblioteca;

public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN BIBLIOTECA           ║");
        System.out.println("║   Universidad — v1.0                      ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        System.out.println();

        GestorBiblioteca gestor = new GestorBiblioteca();
        gestor.iniciar();
    }
}
