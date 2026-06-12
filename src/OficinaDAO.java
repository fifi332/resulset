import java.sql.*;
import java.util.ArrayList;

public class OficinaDAO {
    /**
     * Xestión da táboa oficina en PostgreSQL.
     */

    // Datos de conexión centralizados (evita repetilos en cada método)
    private static final String URL = "jdbc:postgresql://10.0.8.166:5432/empresa";
    private static final String USUARIO = "postgres";
    private static final String CONTRASINAL = "vboxuser";

    // Método para obter unha conexión
    private static Connection conectar() {
        Connection con = null;
        System.out.println("Conectando á base de datos...");
        try {
            con = DriverManager.getConnection(URL, USUARIO, CONTRASINAL);
            System.out.println("Conexión establecida correctamente.\n");
        } catch (SQLException e) {
            System.out.println("Erro realizando a conexión a base de datos: " + e.getMessage());
        }
        return con;
    }

    // Creación da táboa
    public static void crearTaboa() {
        String sql = """
                CREATE TABLE IF NOT EXISTS oficina (
                    cif         VARCHAR(9)   PRIMARY KEY,
                    nome        VARCHAR(100) NOT NULL,
                    direccion   VARCHAR(200) NOT NULL,
                    localidade  VARCHAR(100) NOT NULL,
                    provincia   VARCHAR(100) NOT NULL
                )
                """;

        // O try-with-resources pecha 'con' e 'st' automaticamente ao rematar
        try (Connection con = conectar();
             Statement st = con.createStatement()) {

            if (con == null) return; // Evitamos NullPointerException se non hai rede

            st.execute(sql);
            System.out.println("Táboa 'oficina' creada (ou xa existía).\n");
        } catch (SQLException e) {
            System.out.println("Erro ao crear a táboa: " + e.getMessage());
        }
    }

    // Inserción de datos de exemplo (Corrixidas as comiñas SQL)
    public static void inserirDatosExemplo() {
        // Usamos comiñas simples para os valores de texto en SQL
        String sql1 = "INSERT INTO oficina (cif, nome, direccion, localidade, provincia) VALUES ('B36012345', 'Industrias Galicia S.L.', 'Rúa do Mar 12', 'Vigo', 'Pontevedra')";
        String sql2 = "INSERT INTO oficina (cif, nome, direccion, localidade, provincia) VALUES ('A15098765', 'Construcións do Norte S.A.', 'Avda. da Coruña 45', 'A Coruña', 'A Coruña')";
        String sql3 = "INSERT INTO oficina (cif, nome, direccion, localidade, provincia) VALUES ('B27054321', 'Servizos Lugo S.L.', 'Praza Maior 3', 'Lugo', 'Lugo')";
        String sql4 = "INSERT INTO oficina (cif, nome, direccion, localidade, provincia) VALUES ('A32011223', 'Tecnoloxías Ourense S.A.', 'Rúa Progreso, 88', 'Ourense', 'Ourense')";
        String sql5 = "INSERT INTO oficina (cif, nome, direccion, localidade, provincia) VALUES ('B36099887', 'Pesca e Mar Cooperativa', 'Porto Pesqueiro, s/n', 'Marín', 'Pontevedra')";

        try (Connection con = conectar();
             Statement st = con.createStatement()) {

            if (con == null) return;

            st.executeUpdate(sql1);
            st.executeUpdate(sql2);
            st.executeUpdate(sql3);
            st.executeUpdate(sql4);
            st.executeUpdate(sql5);

            System.out.println("Datos de exemplo insertados correctamente.\n");
        } catch (SQLException e) {
            System.out.println("Erro ao insertar os datos de exemplo: " + e.getMessage());
        }
    }

    // Código descompromado e revisado (Por se queres usalo)
    public static ArrayList<Oficina> importarOficinasPorCif(String cif) {
        ArrayList<Oficina> lista = new ArrayList<>();
        String sql = "SELECT nome, direccion, localidade, provincia FROM oficina WHERE cif = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) return lista;

            ps.setString(1, cif);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String nom = rs.getString("nome");
                    String dir = rs.getString("direccion");
                    String loc = rs.getString("localidade");
                    String prov = rs.getString("provincia");

                    // Nota: Asegúrate de ter o constructor correspondente na clase Oficina
                    Oficina o = new Oficina(nom, dir, loc, prov);
                    lista.add(o);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao importar oficina: " + e.getMessage());
        }
        return lista;
    }

    public static void actualizarOficina(Oficina c, String cif) {
        String sql = "UPDATE oficina SET nome = ?, direccion = ?, localidade = ?, provincia = ? WHERE cif = ?";

        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) return;

            ps.setString(1, c.getNome());
            ps.setString(2, c.getDireccion());
            ps.setString(3, c.getLocalidade());
            ps.setString(4, c.getProvincia());
            ps.setString(5, cif);

            ps.executeUpdate();
            System.out.println("Oficina actualizada correctamente.");

        } catch (SQLException e) {
            System.out.println("Erro ao actualizar a oficina: " + e.getMessage());
        }
    }
}