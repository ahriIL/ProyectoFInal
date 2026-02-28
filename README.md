# Proyecto Final
## Sistema de gestión de una biblioteca

**Objetivo del Proyecto**

El objetivo de esta segunda fase fue implementar y probar un sistema de software previamente diseñado, utilizando la Programación Orientada a Objetos en Java.
Se aplicaron conceptos como:

- Abstracción
- Encapsulamiento
- Herencia
- Polimorfismo
- Conversión de objetos
- Relaciones entre clases

---

Se crearon varias clases que representan los elementos principales del sistema: Persona, Usuario, Libro, Prestamo y Biblioteca.

**Codigo *Persona***

```java

public abstract class Persona {
    
    protected String nombre;
    protected int id;

    public Persona(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract void mostrarInfo();
}

```


**Codigo *Usuario***

```java

public class Usuario extends Persona {

    private int librosPrestados;

    public Usuario(String nombre, int id) {
        super(nombre, id);
        this.librosPrestados = 0;
    }

    public boolean puedePedir() {
        return librosPrestados < 2;
    }

    public void sumarPrestamo() {
        librosPrestados++;
    }

    public void devolverLibro() {
        if (librosPrestados > 0) {
            librosPrestados--;
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Libros prestados: " + librosPrestados);
    }
}

```

**Codigo *Libro***

```java

public class Libro {

    private String titulo;
    private String autor;
    private String editorial;
    private String genero;
    private int ejemplares;
    private int prestados;

    public Libro(String titulo, String autor, String editorial, String genero, int ejemplares) {
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.genero = genero;
        this.ejemplares = ejemplares;
        this.prestados = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDisponibles() {
        return ejemplares - prestados;
    }

    public int getEjemplarea(){
        return ejemplares;
    }

    public String getEditoiral(){
        return editorial;
    }

    public String getAutor(){
        return autor;
    }

    public int getPrestados(){
        return prestados;
    }

    public String getGenero(){
        return genero;
    }

    public int getdisponibles(){
        int dispo = ejemplares - prestados; 
        return dispo;
    }

    public boolean prestar() {
        if (prestados < ejemplares) {
            prestados++;
            return true;
        }
        return false;
    }

    public boolean devolver() {
        if (prestados > 0) {
            prestados--;
            return true;
        }
        return false;
    }
}

```

**Codigo *Prestamo***

```java

public class Prestamo {
    
    private Usuario usuario;
    private Libro libro;

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }
}

```

**Codigo *Biblioteca***

```java

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> libros;
    private ArrayList<Persona> personas;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        libros = new ArrayList<>();
        personas = new ArrayList<>();
        prestamos = new ArrayList<>();
    }

    public void registrarLibro(Libro libro) {
        libros.add(libro);
    }


    public void registrarUsuario(Usuario usuario) {
        personas.add(usuario);
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public ArrayList<Usuario> getUsuarios() {
        ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        for (Persona p : personas) {
            if (p instanceof Usuario) {
                Usuario u = (Usuario) p; // conversión d objetos
                listaUsuarios.add(u);
            }
        }
        return listaUsuarios;
    }

    //buscar usuario x converisón
    public Usuario buscarUsuario(int id) {
        for (Persona p : personas) {
            if (p.getId() == id && p instanceof Usuario) {
                return (Usuario) p;
            }
        }
        return null;
    }

    public boolean prestarLibro(Usuario usuario, Libro libro) {
        if (usuario.puedePedir() && libro.prestar()) {
            usuario.sumarPrestamo();
            prestamos.add(new Prestamo(usuario, libro));
            return true;
        }
        return false;
    }

    public boolean devolverLibro(Usuario usuario, Libro libro) {
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo p = prestamos.get(i);
            if (p.getUsuario() == usuario && p.getLibro() == libro) {
                libro.devolver();
                usuario.devolverLibro();
                prestamos.remove(i);
                return true;
            }
        }

        return false;
    }
}

```

---
## Clase main

La clase Main funciona como interfaz del sistema, permitiendo al usuario interactuar con la biblioteca mediante un menú en consola

```java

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

```
---
## Aplicación de los conceptos de POO dentro del código

**Abstracción**

La abstracción se implemento en la clase Persona, la cual fue declarada como  abstracta:
``` java
public abstract class Persona
```
---
**Herencia**

La herencia se aplico en la clase Usuario, que extiende de Persona:
```java
public class Usuario extends Persona
```
---
**Polimorfismo**

El polimorfismo se aplicó al sobrescribir el método mostrarInfo() en la clase Usuario:
```java
@Override
public void mostrarInfo()
```
---
**Encapsulamiento**


El encapsulamiento se aplico declarando los atributos como private en todas las clases, por ejemplo en Libro:
```java
private int ejemplares;
private int prestados;
```
---

**Conversión de Objetos**

La conversión de objetos se implementó en la clase Biblioteca al almacenar objetos Usuario dentro de una lista de tipo Persona:

```java
private ArrayList<Persona> personas;
```
Posteriormente, al recuperar un usuario, se realiza una conversión explícita
```java
if (p instanceof Usuario) {
    Usuario u = (Usuario) p;
}
```
---
**Relaciones entre clases**

La clase Prestamo establece una relación de asociación entre Usuario y Libro.
La clase Biblioteca contiene listas de objetos (Libro, Persona, Prestamo), lo que representa una relación de composición.

```java
prestamos.add(new Prestamo(usuario, libro));
```
---
## Código en funcionaminto

Para comprobar el funcionamiento del sistema, se realizaron distintos escenarios de prueba, como intentar consultar libros cuando no hay registros en la biblioteca, visualizar usuarios sin usuarios previamente registrados y realizar préstamos o devoluciones sin haber agregado información.

![Prueba de error](imagen1.png)

Comprobaremos el escenario en el cual existan usuarios registrados, pero no haya libros registrados. Para ello, se agregarán dos usuarios con nombres e IDs diferentes.

![Prueba de error](imagen2.png)
![Prueba de error](imagen3.png)

Podemos observar que no hay libros registrados sin embargo si registraron usuarios

---

Regustraremos dos libros en nuestro sistema biblotecario, para seguir comprobando el funcionamiento de este.

![](imagen4.png)

Comprobaremos que se hayan registrado estos dos libros, al consultarlos

![](imagen5.png)

Haremos el prestamo de libtos a los dos usuarios, recordemos que hay limite de dos libros máximo por usuario. Con el primer usuario haremos el prestamo de un solo libro, con el segundo intentaremos de hacer el prestamo de más de dos libros

![](imagen7.png)
![](imagen8.png)

Al intentar realizar el tercer prestamo con el segundo usuario nos debe de indicar que no se ha podido realizar el prestamo

![](imagen9.png)

Ahora, que pasaria si ingresamos un ID falso o incorrecto dentro de nuestro sistema para el prestamo o devolcuvión de los libros.

![Eroor ID](imagen10.png)
![Error ID](imagen11.png)

---

Ahora consultaremos que libros fueron prestados y la cantidad de libros prestados, ejemplares que existen y los libros disponibles.

![](imagen12.png)

Haremos la devolcuión del segundo libro con el segundo usario y volveremos a confirmar la devolcuión de este al consultar los libros.

![](imagen13.png)
![](imagen14.png)

En este gestor de biblioteca se aplicó los conceptos fundamentales de la Programación Orientada a Objetos en Java, como la abstracción, herencia, polimorfismo y conversión de objetos. 