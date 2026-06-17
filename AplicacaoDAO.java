import java.sql.Connection;
import java.sql.PreparedStatement;

public class AplicacaoDAO {

    public static void inserir(Aplicacao aplicacao) {

        try {

            Connection con = Conexao.conectar();

            String sql =
                    "INSERT INTO aplicacao " +
                            "(data_aplicacao,dose,id_paciente,id_vacina) " +
                            "VALUES (?,?,?,?)";

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            stmt.setString(
                    1,
                    aplicacao.getDataAplicacao());

            stmt.setInt(
                    2,
                    aplicacao.getDose());

            stmt.setInt(
                    3,
                    aplicacao.getIdPaciente());

            stmt.setInt(
                    4,
                    aplicacao.getIdVacina());

            stmt.executeUpdate();

            System.out.println(
                    "Aplicação cadastrada!");

            con.close();

        } catch(Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }
    public static void listar() {

        try {

            Connection con = Conexao.conectar();

            String sql =
                    "SELECT p.nome, " +
                            "v.nome_vacina, " +
                            "a.dose, " +
                            "a.data_aplicacao " +
                            "FROM aplicacao a " +
                            "JOIN paciente p ON p.id_paciente = a.id_paciente " +
                            "JOIN vacina v ON v.id_vacina = a.id_vacina";

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            var rs = stmt.executeQuery();

            System.out.println("\n=== APLICAÇÕES REGISTRADAS ===");

            while(rs.next()) {

                System.out.println("----------------------");
                System.out.println("Paciente: " + rs.getString("nome"));
                System.out.println("Vacina: " + rs.getString("nome_vacina"));
                System.out.println("Dose: " + rs.getInt("dose"));
                System.out.println("Data: " + rs.getDate("data_aplicacao"));
            }

            con.close();

        } catch(Exception e) {

            System.out.println(e.getMessage());
        }
    }
}
