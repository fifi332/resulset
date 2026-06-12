import java.net.URI;
import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;


public class AnimalDAO {

    private static final String URL = "jdbc:postgresql://10.0.8.166:5432/animal";
    private static final String USUARIO = "postgres";
    private static final String PASSWORD = "vboxuser";


    // Conexión

    private static Connection conectar() {
        Connection con = null;
        System.out.println("Conectando á base de datos...");
        try {
            con = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión establecida correctamente.\n");
        } catch (SQLException e) {
            System.out.println("Erro realizando a conexión a base de datos: " + e.getMessage());
        }
        return con;
    }


    // creación da táboa

    public static void crearTaboa()  {
        String sql = """
                CREATE TABLE IF NOT EXISTS animal (
                    codigo_identificacion VARCHAR(20)  PRIMARY KEY,
                    raza                  VARCHAR(50)  NOT NULL,
                    sexo                  CHAR(1)      NOT NULL CHECK (sexo IN ('M', 'F')),
                    data_nacemento        DATE         NOT NULL,
                    peso_kg               NUMERIC(6,2) NOT NULL CHECK (peso_kg > 0)
                )
                """;
        try (Connection con = conectar();
             Statement st = con.createStatement()) {

            if (con == null) return;

            st.execute(sql);
            System.out.println("Táboa 'animal' creada (ou xa existía).\n");
        } catch (SQLException e) {
            System.out.println("Erro ao crear a táboa: " + e.getMessage());
        }
    }



    // inserción de datos de exemplo

    public static void inserirDatosExemplo()  {

            String sql1 = "INSERT INTO animal (codigo_identificacion, raza, sexo, data_nacemento, peso_kg) VALUES ('ES341000000001', 'Rubia Galega',  'F', Date.valueOf(LocalDate.of(2022, 3, 15)), 420.5) ";
            String sql2 = "INSERT INTO animal (codigo_identificacion, raza, sexo, data_nacemento, peso_kg) VALUES ('ES341000000002', 'Rubia Galega',  'M', Date.valueOf(LocalDate.of(2021, 7,  2)), 680.0) ";
            String sql3 = "INSERT INTO animal (codigo_identificacion, raza, sexo, data_nacemento, peso_kg) VALUES ('ES341000000003', 'Frisona',        'F', Date.valueOf(LocalDate.of(2023, 1, 20)), 310.0) ";
            String sql4 = "INSERT INTO animal (codigo_identificacion, raza, sexo, data_nacemento, peso_kg) VALUES ('ES341000000004', 'Cachena',       'F', Date.valueOf(LocalDate.of(2020, 9, 10)), 195.5) ";
            String sql5 = "INSERT INTO animal (codigo_identificacion, raza, sexo, data_nacemento, peso_kg) VALUES ('ES341000000006', 'Limousin',      'F', Date.valueOf(LocalDate.of(2022, 11, 8)), 390.0) ";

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

    public static ArrayList<String> obterCodigoIdentificacionPorData(LocalDate data){
        ArrayList<String> codigos = new ArrayList<>();
        return codigos;
    }

    public static double calculoPesoCarneCanal(int porcentaxe){
        double pesoTotal = 0.0;
        return pesoTotal * porcentaxe / 100;

    }

}

