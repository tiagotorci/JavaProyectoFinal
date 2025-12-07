import java.util.ArrayList;
import java.util.Scanner;

public class main {

    static ArrayList<Libro> libros = new ArrayList<>();
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        do{
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1) Agregar libro");
            System.out.println("2) Listar libros");
            System.out.println("3) Registrar usuario");
            System.out.println("4) Listar usuarios");
            System.out.println("5) Salir.");
            System.out.print("Elegir opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if(opcion == 1){
                agregarLibro();
            }
            else if(opcion == 2){
                listarLibros();
            }
            else if(opcion == 3){
                registrarUsuario();
            }
            else if(opcion == 4){
                listarUsuarios();
            }

        }while(opcion != 5);

        System.out.println("Programa finalizado.");
    }
    public static void agregarLibro(){
        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Año: ");
        int anio = sc.nextInt();
        sc.nextLine();

        libros.add(new Libro(titulo, autor, anio)); 
        System.out.println("Libro agregado.");
    }

    public static void listarLibros(){
        if (libros.isEmpty()) {
            System.out.println("No hay libros cargados.");
        }else{
            System.out.println("-- Lista de libros --");
            for(Libro l : libros){
                l.mostrarInfo();
            }
        }
    }       

    public static void registrarUsuario(){
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("DNI: ");
        String dni = sc.nextLine();

        usuarios.add(new Usuario(nombre,dni));
        System.out.println("Usuario registrado..");
    }

    public static void listarUsuarios(){
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados. ");
        }else{
            System.out.println("-- Lista de usuarios --");
            for(Usuario u : usuarios){
                u.mostrarUsuario();
            }
        }
    }


}
