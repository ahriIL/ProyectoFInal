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