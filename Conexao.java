import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/vacinacao";

    private static final String USER = "root";

    private static final String PASSWORD = "Mateus@123";

    public static Connection conectar() {

        try {

            Connection con =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD);

            System.out.println("Conectado!");

            return con;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return null;
        }
    }
}