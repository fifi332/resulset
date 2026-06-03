
import java.sql.*;

public class ConexionJava {
    public static void main(String[] args){
        Connection conexion;
        Statement sentencia;
        PreparedStatement sentenciaP;
        ResultSet resultados;
        String sql;
        String url = "jdbc:postgresql://10.0.8.166:5432/usuarios";
        try{
            conexion = DriverManager.getConnection(url, "postgres", "vboxuser");
            System.out.println("conectado");
            String crearTablaSql = "CREATE TABLE persoas(nome VARCHAR(50),"
                                            +"dni VARCHAR (9), edade INTEGER);";
            //sentencia = conexion.createStatement();
            /*sentencia.execute(crearTablaSql); //Solo se ejecuta una vez para crear la tabla.
            sentencia.executeUpdate("INSERT INTO  persoas(nome,dni,edade)"
                                            +"VALUES ('Pepe','1234J','23')");
            sentencia.executeUpdate("INSERT INTO  persoas(nome,dni,edade)"
                                            +"VALUES ('Ana','5678L','34')");*/

            sql = "INSERT INTO  persoas(nome,dni,edade) VALUES (?,?,?)";
            sentenciaP = conexion.prepareStatement(sql);
            sentenciaP.setString(1,"Roque");
            sentenciaP.setString(2,"9876D");
            sentenciaP.setInt(3,41);
            sentenciaP.executeUpdate();
        sql = "SELECT nome, dni, edade FROM persoas";
        sentenciaP = conexion.prepareStatement(sql);
        resultados = sentenciaP.executeQuery();
        while (resultados.next()){
            String n = resultados.getString("nome");
            String d = resultados.getString("dni");
            int e = resultados.getInt("edade");
            System.out.println("Nome: "+ n +", "+ d +", " + e);
        }

        resultados.close();
        sentenciaP.close();
        conexion.close();

            UsuarioDAO.crearUsuario(new Persoa2("Manuel","4321K", 28));
            System.out.println(UsuarioDAO.obterUsuario("4321K")); // <--- Imprime la info del objeto
            UsuarioDAO.eliminarUsuario("9876D");
            UsuarioDAO.eliminarUsuario("4321K"); // <--- Aquí destruyes a Manuel de la BD
            UsuarioDAO.mostrarUsuariosAlReves(); // <--- Manuel ya no saldrá aquí porque lo borraste arriba
            UsuarioDAO.modificarUsuario("5678L"); // <--- Modificas a Pepe, pero no a Manuel porque lo borraste
            System.out.println(UsuarioDAO.obterUsuario("5678L")); // <--- Aquí

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
