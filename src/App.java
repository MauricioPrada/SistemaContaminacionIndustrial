import dao.EmpresaDAO;
import modelo.Empresa;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        EmpresaDAO dao = new EmpresaDAO();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE CONTAMINACIÓN INDUSTRIAL =====");
            System.out.println("1. Registrar empresa");
            System.out.println("2. Listar empresas");
            System.out.println("3. Actualizar empresa");
            System.out.println("4. Eliminar empresa");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();

                    System.out.print("Ubicación: ");
                    String ubicacion = teclado.nextLine();

                    Empresa empresa = new Empresa(nombre, ubicacion);

                    dao.insertar(empresa);

                    break;

                case 2:

                    dao.listar();

                    break;

                case 3:

                    System.out.print("ID de la empresa: ");
                    int id = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = teclado.nextLine();

                    System.out.print("Nueva ubicación: ");
                    String nuevaUbicacion = teclado.nextLine();

                    Empresa empresaActualizar = new Empresa(id, nuevoNombre, nuevaUbicacion);

                    dao.actualizar(empresaActualizar);

                    break;

                case 4:

                    System.out.print("ID de la empresa a eliminar: ");
                    int idEliminar = teclado.nextInt();

                    dao.eliminar(idEliminar);

                    break;

                case 5:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opción no válida.");

            }

        } while (opcion != 5);

        teclado.close();

    }

}