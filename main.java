import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        while (true) {

            System.out.println();
            System.out.println("━━━━━━━━ Biblioteca ━━━━━━━━");
            System.out.println("¿Qué desea hacer?");
            System.out.println(
                    "1. Registrar libros\n" +
                            "2. Consultar libros\n" +
                            "3. Ver usuarios\n" +
                            "4. Registrar usuario\n" +
                            "5. Préstamo\n" +
                            "6. Devolución\n" +
                            "7. Salir");
            System.out.print("Ingrese un número: ");

            String usuarioOpc = sc.nextLine();

            System.out.println();

            switch (usuarioOpc) {

                case "1":
                    System.out.println("━━━━ Registrar libro ━━━━");

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();

                    System.out.print("Género: ");
                    String genero = sc.nextLine();

                    System.out.print("Ejemplares: ");
                    int ejemplares = sc.nextInt();

                    biblioteca.registrarLibro(
                            new Libro(titulo, autor, editorial, genero, ejemplares));

                    sc.nextLine();

                    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    System.out.println("Libro registrado correctamente.");
                    break;

                case "2":
                    System.out.println("━━━━ Lista de libros ━━━━");

                    if (biblioteca.getLibros().isEmpty()) {
                        System.out.println("No hay libros registrados.");
                        break;
                    }

                    for (Libro l : biblioteca.getLibros()) {
                        System.out.println("━━━━ " + l.getTitulo() + " ━━━━");
                        System.out.println("Autor: " + l.getAutor());
                        System.out.println("Editorial: " + l.getEditoiral());
                        System.out.println("Genero: " + l.getGenero());
                        System.out.println("Disponibles: " + l.getDisponibles());
                        System.out.println("Ejemplares: " + l.getEjemplarea());
                        System.out.println("Prestados: " + l.getPrestados());
                        System.out.println("Disponibles: " + l.getDisponibles());
                        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                        System.out.println();
                    }
                    break;

                case "3":
                    System.out.println("━━━━ Lista de usuarios ━━━━");

                    if (biblioteca.getUsuarios().isEmpty()) {
                        System.out.println("No hay usuarios registrados.");
                        break;
                    }

                    for (Usuario u : biblioteca.getUsuarios()) {
                        u.mostrarInfo();
                        System.out.println();
                    }
                    break;

                case "4":
                    System.out.println("━━━━ Registrar usuario ━━━━");

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    biblioteca.registrarUsuario(new Usuario(nombre, id));

                    sc.nextLine();

                    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    System.out.println("Usuario registrado correctamente.");
                    break;

                case "5":
                    System.out.println("━━━━ Préstamo ━━━━");

                    if (biblioteca.getUsuarios().isEmpty()) {
                        System.out.println("No hay usuarios registrados.");
                        break;
                    }

                    if (biblioteca.getLibros().isEmpty()) {
                        System.out.println("No hay libros registrados.");
                        break;
                    }

                    System.out.print("ID del usuario: ");
                    int idPrestamo = sc.nextInt();

                    sc.nextLine();
                    Usuario usuario = biblioteca.buscarUsuario(idPrestamo);

                    if (usuario == null) {
                        System.out.println("Usuario no encontrado.");
                        break;
                    }

                    if (biblioteca.getLibros().isEmpty()) {
                        System.out.println("No hay libros registrados.");
                        break;
                    }

                    for (int i = 0; i < biblioteca.getLibros().size(); i++) {
                        Libro l = biblioteca.getLibros().get(i);
                        System.out.println((i + 1) + ". " + l.getTitulo()
                                + " | Disponibles: " + l.getDisponibles());
                    }

                    System.out.print("Seleccione número de libro: ");
                    int indexLibro = sc.nextInt() - 1;

                    if (indexLibro >= 0 && indexLibro < biblioteca.getLibros().size()) {

                        Libro libro = biblioteca.getLibros().get(indexLibro);

                        if (biblioteca.prestarLibro(usuario, libro)) {
                            System.out.println();
                            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                            System.out.println("Préstamo realizado correctamente.");
                        } else {
                            System.out.println();
                            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                            System.out.println("No se pudo realizar el préstamo.");
                        }

                    } else {
                        System.out.println();
                        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                        System.out.println("Libro inválido.");
                    }
                    break;

                case "6":
                    System.out.println("━━━━ Devolución ━━━━");

                    if (biblioteca.getUsuarios().isEmpty()) {
                        System.out.println("No hay usuarios registrados.");
                        break;
                    }

                    if (biblioteca.getLibros().isEmpty()) {
                        System.out.println("No hay libros registrados.");
                        break;
                    }

                    System.out.print("ID del usuario: ");
                    int IDusuario = sc.nextInt();

                    sc.nextLine();

                    Usuario usuarioN = biblioteca.buscarUsuario(IDusuario);

                    if (usuarioN == null) {
                        System.out.println("Usuario no encontrado.");
                        break;
                    }

                    if (biblioteca.getLibros().isEmpty()) {
                        System.out.println("No hay libros registrados.");
                        break;
                    }

                    for (int i = 0; i < biblioteca.getLibros().size(); i++) {
                        System.out.println((i + 1) + ". " +
                                biblioteca.getLibros().get(i).getTitulo());
                    }

                    System.out.print("Seleccione número de libro: ");
                    int indexDev = sc.nextInt() - 1;

                    if (indexDev >= 0 && indexDev < biblioteca.getLibros().size()) {

                        Libro libro = biblioteca.getLibros().get(indexDev);

                        if (biblioteca.devolverLibro(usuarioN, libro)) {
                            System.out.println("Libro devuelto correctamente.");
                        } else {
                            System.out.println("No se pudo devolver el libro.");
                        }

                    } else {
                        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                        System.out.println("Libro inválido.");
                    }
                    break;

                case "7":
                    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    System.out.println("Saliendo del sistema...");
                    sc.close();
                    return;

                default:
                    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    System.out.println("Opción inválida.");
            }
        }

    }
}