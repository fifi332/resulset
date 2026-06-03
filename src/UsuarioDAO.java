
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class UsuarioDAO {
    private static Connection conectaBD(String ip, int porto, String nomeBD, String usuario, String contrasinal) {
        Connection con = null;
        String url = "jdbc:postgresql://" + ip.strip() + ":" + porto + "/" + nomeBD.strip();
        try {
            con = DriverManager.getConnection(url, usuario, contrasinal);
        } catch (SQLException e) {
            System.out.println("Erro o conectar co servidor: "+ ip + ":" + porto);
        }
        return con;
    }

    public static void crearUsuario (Persoa2 usuario) {
        if (usuario != null){
            Connection conexion = conectaBD("10.0.8.166", 5432, "usuarios", "postgres", "vboxuser");
            String sql = "INSERT INTO persoas(nome, dni, edade) VALUES ( ? , ? , ? )";
            try {
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                sentencia.setString(1, usuario.getNome());
                sentencia.setString(2, usuario.getDNI());
                sentencia.setInt(3, usuario.getEdade());

                sentencia.executeUpdate();
                sentencia.close();
                conexion.close();
            } catch (SQLException erro){
                System.out.println("Erro o insertar usuario: " + erro.toString());
            }
        }
    }

    public static Persoa2 obterUsuario(String dni){
        Persoa2 p = null;
        if (dni != null && dni.length() != 0){
            Connection conexion = conectaBD("10.0.8.166", 5432, "usuarios", "postgres", "vboxuser");
            String sql = "SELECT nome, dni, edade FROM persoas WHERE dni=?";
            try {
                // CAMBIO: Cambiamos CONCUR_READ_ONLY por CONCUR_UPDATABLE
                PreparedStatement sentencia = conexion.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                sentencia.setString(1, dni);
                ResultSet consulta = sentencia.executeQuery();

                if (consulta.next()) {
                    String nom = consulta.getString("nome");
                    String d = consulta.getString("dni");
                    int ed = consulta.getInt("edade");

                    // Ejemplo de cómo podrías usar el CONCUR_UPDATABLE aquí si quisieras:
                    // consulta.updateString("nome", "Nuevo Nombre");
                    // consulta.updateRow(); // Esto impactaría directamente en la base de datos

                    consulta.beforeFirst();
                    p = new Persoa2(nom, d, ed);
                }

                consulta.close();
                sentencia.close();
                conexion.close();
            } catch (SQLException erro){
                System.out.println("Erro o obter usuario con updatable: " + erro.toString());
            }
        }
        return p;
    }

    public static void eliminarUsuario(String dni) {
        if (dni != null && !dni.strip().isEmpty()) {
            Connection conexion = conectaBD("10.0.8.166", 5432, "usuarios", "postgres", "vboxuser");
            if (conexion == null) return;

            String sql = "DELETE FROM persoas WHERE dni = ?";

            try {
                PreparedStatement sentencia = conexion.prepareStatement(sql);
                sentencia.setString(1, dni.strip());

                int filasAfectadas = sentencia.executeUpdate();

                if (filasAfectadas > 0) {
                    System.out.println("Usuario con DNI " + dni + " eliminado correctamente.");
                } else {
                    System.out.println("Non se atopou ningún usuario con DNI: " + dni);
                }

                sentencia.close();
                conexion.close();
            } catch (SQLException erro) {
                System.out.println("Erro o eliminar o usuario: " + erro.toString());
            }
        } else {
            System.out.println("O DNI proporcionado non é válido.");
        }
    }

    public static void modificarUsuario(String dni) {
        if (dni != null && dni.length() != 0) {
            Connection conexion = conectaBD("10.0.8.166", 5432, "usuarios", "postgres", "vboxuser");
            String sql = "SELECT nome, dni, edade FROM persoas WHERE dni=?";

            try {
                PreparedStatement sentencia = conexion.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_UPDATABLE
                );

                sentencia.setString(1, dni);
                ResultSet consulta = sentencia.executeQuery();

                if (consulta.first()) {
                    Scanner teclado = new Scanner(System.in);

                    System.out.println("Escribe o novo nome: ");
                    String novoNome = teclado.nextLine(); // Se pide por consola

                    System.out.println("Escribe a nova edade: ");
                    int novaEdade = teclado.nextInt(); // Se pide por consola
                    teclado.nextLine();

                    consulta.updateString("nome", novoNome);
                    consulta.updateInt("edade", novaEdade);
                    consulta.updateRow(); // Guarda en la BD

                    System.out.println("Usuario modificado correctamente na base de datos.");
                } else {
                    System.out.println("Non se atopou ningún usuario con ese DNI.");
                }

                consulta.close();
                sentencia.close();
                conexion.close();

            } catch (SQLException erro) {
                System.out.println("Erro o modificar o usuario: " + erro.toString());
            }
        }
    }

    public static void mostrarUsuariosAlReves() {
        Connection conexion = conectaBD("10.0.8.166", 5432, "usuarios", "postgres", "vboxuser");
        if (conexion == null) return;

        String sql = "SELECT nome, dni, edade FROM persoas";

        try {
            PreparedStatement sentencia = conexion.prepareStatement(
                    sql,
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY
            );

            ResultSet consulta = sentencia.executeQuery();
            consulta.afterLast();

            System.out.println("--- Listado de usuarios (Del último al primero) ---");
            while (consulta.previous()) {
                String nom = consulta.getString("nome");
                String d = consulta.getString("dni");
                int ed = consulta.getInt("edade");

                System.out.println("Nome: " + nom + " | DNI: " + d + " | Edade: " + ed);
            }

            consulta.close();
            sentencia.close();
            conexion.close();

        } catch (SQLException erro) {
            System.out.println("Erro o ler os usuarios ó revés: " + erro.toString());
        }


    }
}