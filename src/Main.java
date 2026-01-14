import java.util.Scanner;

public class Main {

    /**
     * Programa que da acceso a una app si el nombre de usuario y la contraseña son correctas
     * @author Hugo
     */

    static int finder(String[] users, String search) {

        /**
         * Busca un usuario dentro de un array de usuarios
         * @param users Array con todos los usuarios
         * @param search Usuario a buscar
         * @return Devuelve la posicion del usuario si la encuentra o -1 si no se encuentra
         */

        for (int i = 0; i < users.length; i++) {
            if (search.equals(users[i])) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        /**
         * Metodo prinicpal del programa
         * Solicita el nombre de usuario y contraseña. Si la posicion del nombre de usuario en su array y el de la
         * contraseña coinciden, el programa dara acceso al usuario, si no, mostrará un mensaje de que o bien el
         * nombre de usuario o contraseña son incorrectos y volvera a pedir al usuario que introduzca sus datos hasta
         * estos sean correctos
         *
         * @param args Argumentos de línea de comandos
         *
         */

        Scanner sc = new Scanner(System.in);

        String[] users = {"User1", "User2", "User3"};
        String[] passwords = {"Pass1", "Pass2", "Pass3"};

        boolean acceso = false;

        while (!acceso) {
            try {
                System.out.print("Escribe tu nombre de usuario: ");
                String usuario = sc.next();

                System.out.print("Escribe tu contraseña: ");
                String contraseña = sc.next();

                int posicionUsuario = finder(users, usuario);

                if (posicionUsuario == -1 || !contraseña.equals(passwords[posicionUsuario])) {
                    throw new IllegalArgumentException("Usuario o contraseña incorrectos");
                }

                System.out.println("Acceso concedido");
                acceso = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Inténtalo de nuevo\n");
            }
        }

        sc.close();
    }
}
