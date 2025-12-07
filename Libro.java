public class Libro {
    private String titulo;
    private String autor;
    private int anio;

    public Libro(String titulo,String autor,int anio){
        this.titulo=titulo;
        this.autor=autor;
        this.anio=anio;
    }

    public String getAutor(){ 
        return autor;
    }

    public int getAnio(){
        return anio;
    }

    public String getTitulo(){
        return titulo;
    }

    public void mostrarInfo(){
        System.out.println(titulo + " - Autor: " + autor + " - Edicion: " + anio);

    }
}
