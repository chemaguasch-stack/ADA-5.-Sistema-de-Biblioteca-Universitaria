package biblioteca.menu;

import biblioteca.interfaces.Prestable;
import biblioteca.modelo.*;
import biblioteca.transacciones.Transaccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestorBiblioteca {

    private List<MaterialBiblioteca> catalogo;
    private List<Usuario>            usuarios;
    private List<Transaccion>        historial;
    private final Scanner scanner;

    public GestorBiblioteca() {
        this.catalogo  = new ArrayList<>();
        this.usuarios  = new ArrayList<>();
        this.historial = new ArrayList<>();
        this.scanner   = new Scanner(System.in);
        cargarDatosDemostracion();
    }

    // ─────────────────────────────────────────────
    //  Datos iniciales de demostración
    // ─────────────────────────────────────────────
    private void cargarDatosDemostracion() {
        catalogo.add(new Libro("L001", "Clean Code", "Robert C. Martin", 2008,
                "978-0132350884", 431));
        catalogo.add(new Libro("L002", "El Quijote", "Miguel de Cervantes", 1605,
                "978-8467027631", 1200));
        catalogo.add(new Revista("R001", "Scientific American", "Springer Nature", 2024,
                312, "Mensual"));
        catalogo.add(new Tesis("T001", "IA Aplicada en Medicina", "Ana García", 2023,
                "Ingeniería Biomédica", "Maestría", false));
        catalogo.add(new Tesis("T002", "Economía Digital", "Carlos López", 2022,
                "Economía", "Doctorado", true));

        usuarios.add(new Usuario("U001", "María Martínez", "maria@uni.edu", "Estudiante"));
        usuarios.add(new Usuario("U002", "Prof. Rodríguez", "prof.rod@uni.edu", "Docente"));

        historial.add(new Transaccion(null, null, "INICIO_SISTEMA",
                "Sistema de Biblioteca Universitaria iniciado"));
    }

    // ─────────────────────────────────────────────
    //  MENÚ PRINCIPAL
    // ─────────────────────────────────────────────
    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerEntero("  Seleccione una opción: ");
            System.out.println();
            switch (opcion) {
                case 1 -> registrarMaterial();
                case 2 -> registrarUsuario();
                case 3 -> prestarMaterial();
                case 4 -> devolverMaterial();
                case 5 -> consultarDisponibles();
                case 6 -> verHistorial();
                case 7 -> continuar = salir();
                default -> System.out.println("  ⚠ Opción inválida. Intente de nuevo.\n");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║     BIBLIOTECA UNIVERSITARIA - MENÚ       ║");
        System.out.println("╠═══════════════════════════════════════════╣");
        System.out.println("║  1. Registrar material                    ║");
        System.out.println("║  2. Registrar usuario                     ║");
        System.out.println("║  3. Prestar material                      ║");
        System.out.println("║  4. Devolver material                     ║");
        System.out.println("║  5. Consultar materiales disponibles      ║");
        System.out.println("║  6. Ver historial de transacciones        ║");
        System.out.println("║  7. Salir                                 ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }

    // ─────────────────────────────────────────────
    //  1. REGISTRAR MATERIAL
    // ─────────────────────────────────────────────
    private void registrarMaterial() {
        System.out.println("── Registrar Material ──────────────────────");
        System.out.println("  Tipo de material:");
        System.out.println("  1. Libro   2. Revista   3. Tesis");
        int tipo = leerEntero("  Seleccione: ");

        String id     = leerTexto("  ID        : ");
        if (buscarMaterial(id) != null) {
            System.out.println("  ⚠ Ya existe un material con ese ID.\n");
            return;
        }
        String titulo = leerTexto("  Título    : ");
        String autor  = leerTexto("  Autor/Ed. : ");
        int    anio   = leerEntero("  Año       : ");

        MaterialBiblioteca nuevo = null;

        switch (tipo) {
            case 1 -> {
                String isbn  = leerTexto("  ISBN      : ");
                int    pags  = leerEntero("  Páginas   : ");
                nuevo = new Libro(id, titulo, autor, anio, isbn, pags);
            }
            case 2 -> {
                int    edicion       = leerEntero("  N° Edición: ");
                String periodicidad  = leerTexto("  Periodic. : ");
                nuevo = new Revista(id, titulo, autor, anio, edicion, periodicidad);
            }
            case 3 -> {
                String carrera   = leerTexto("  Carrera   : ");
                String grado     = leerTexto("  Grado     : ");
                String solaSala  = leerTexto("  Solo sala (s/n): ");
                nuevo = new Tesis(id, titulo, autor, anio, carrera, grado,
                        solaSala.equalsIgnoreCase("s"));
            }
            default -> { System.out.println("  ⚠ Tipo no válido.\n"); return; }
        }

        catalogo.add(nuevo);
        historial.add(new Transaccion(null, id, "REGISTRO_MATERIAL",
                "Registrado: " + titulo));
        System.out.println("  ✔ Material registrado exitosamente.\n");
        nuevo.mostrarInfo();
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  2. REGISTRAR USUARIO
    // ─────────────────────────────────────────────
    private void registrarUsuario() {
        System.out.println("── Registrar Usuario ───────────────────────");
        String id = leerTexto("  ID       : ");
        if (buscarUsuario(id) != null) {
            System.out.println("  ⚠ Ya existe un usuario con ese ID.\n");
            return;
        }
        String nombre = leerTexto("  Nombre   : ");
        String correo = leerTexto("  Correo   : ");
        System.out.println("  Tipo: 1.Estudiante  2.Docente  3.Investigador");
        int    tipo   = leerEntero("  Seleccione: ");
        String[] tipos = {"Estudiante", "Docente", "Investigador"};
        String tipoStr = (tipo >= 1 && tipo <= 3) ? tipos[tipo - 1] : "Estudiante";

        Usuario nuevo = new Usuario(id, nombre, correo, tipoStr);
        usuarios.add(nuevo);
        historial.add(new Transaccion(id, null, "REGISTRO_USUARIO",
                "Registrado: " + nombre));
        System.out.println("  ✔ Usuario registrado exitosamente.\n");
        nuevo.mostrarInfo();
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  3. PRESTAR MATERIAL
    // ─────────────────────────────────────────────
    private void prestarMaterial() {
        System.out.println("── Préstamo de Material ────────────────────");
        String idUsuario   = leerTexto("  ID Usuario  : ");
        String idMaterial  = leerTexto("  ID Material : ");

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) { System.out.println("  ⚠ Usuario no encontrado.\n"); return; }

        MaterialBiblioteca material = buscarMaterial(idMaterial);
        if (material == null) { System.out.println("  ⚠ Material no encontrado.\n"); return; }

        if (!(material instanceof Prestable prestable)) {
            System.out.println("  ⚠ Este material no es prestable.\n");
            return;
        }

        boolean exito = prestable.prestar(usuario);
        if (exito) {
            historial.add(new Transaccion(idUsuario, idMaterial, "PRÉSTAMO",
                    usuario.getNombre() + " prestó: " + material.getTitulo()));
            System.out.printf("  ✔ Préstamo registrado: \"%s\" → %s%n%n",
                    material.getTitulo(), usuario.getNombre());
        } else {
            System.out.println("  ✗ No se pudo realizar el préstamo (material no disponible).\n");
        }
    }

    // ─────────────────────────────────────────────
    //  4. DEVOLVER MATERIAL
    // ─────────────────────────────────────────────
    private void devolverMaterial() {
        System.out.println("── Devolución de Material ──────────────────");
        String idUsuario  = leerTexto("  ID Usuario  : ");
        String idMaterial = leerTexto("  ID Material : ");

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) { System.out.println("  ⚠ Usuario no encontrado.\n"); return; }

        MaterialBiblioteca material = buscarMaterial(idMaterial);
        if (material == null) { System.out.println("  ⚠ Material no encontrado.\n"); return; }

        if (!(material instanceof Prestable prestable)) {
            System.out.println("  ⚠ Este material no es prestable.\n");
            return;
        }

        boolean exito = prestable.devolver(usuario);
        if (exito) {
            historial.add(new Transaccion(idUsuario, idMaterial, "DEVOLUCIÓN",
                    usuario.getNombre() + " devolvió: " + material.getTitulo()));
            System.out.printf("  ✔ Devolución registrada: \"%s\" por %s%n%n",
                    material.getTitulo(), usuario.getNombre());
        } else {
            System.out.println("  ✗ No se pudo registrar la devolución.\n");
        }
    }

    // ─────────────────────────────────────────────
    //  5. CONSULTAR DISPONIBLES (polimorfismo)
    // ─────────────────────────────────────────────
    private void consultarDisponibles() {
        System.out.println("── Materiales Disponibles ──────────────────");
        long disponibles = catalogo.stream().filter(MaterialBiblioteca::isDisponible).count();
        System.out.printf("  Total en catálogo: %d  |  Disponibles: %d%n%n",
                catalogo.size(), disponibles);

        // Uso polimórfico: iteramos sobre MaterialBiblioteca y llamamos mostrarInfo()
        for (MaterialBiblioteca m : catalogo) {
            if (m.isDisponible()) {
                m.mostrarInfo();   // ← polimorfismo en acción
                System.out.println();
            }
        }
        if (disponibles == 0) System.out.println("  (No hay materiales disponibles)\n");
    }

    // ─────────────────────────────────────────────
    //  6. HISTORIAL DE TRANSACCIONES
    // ─────────────────────────────────────────────
    private void verHistorial() {
        System.out.println("── Historial de Transacciones ──────────────");
        System.out.printf("  Total de registros: %d%n%n", historial.size());
        for (Transaccion t : historial) {
            System.out.println("  " + t);
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    //  7. SALIR
    // ─────────────────────────────────────────────
    private boolean salir() {
        historial.add(new Transaccion(null, null, "FIN_SESIÓN",
                "Sistema cerrado correctamente"));
        System.out.println("  ¡Hasta pronto! Sesión cerrada.\n");
        scanner.close();
        return false;
    }

    // ─────────────────────────────────────────────
    //  Helpers de búsqueda
    // ─────────────────────────────────────────────
    private MaterialBiblioteca buscarMaterial(String id) {
        return catalogo.stream()
                .filter(m -> m.getId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    private Usuario buscarUsuario(String id) {
        return usuarios.stream()
                .filter(u -> u.getId().equalsIgnoreCase(id))
                .findFirst().orElse(null);
    }

    // ─────────────────────────────────────────────
    //  Helpers de lectura
    // ─────────────────────────────────────────────
    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠ Ingrese un número válido.");
            }
        }
    }
}
