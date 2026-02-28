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