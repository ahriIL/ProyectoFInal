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