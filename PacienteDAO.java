import java.sql.Connection;
import java.sql.PreparedStatement;

public class PacienteDAO {

    public static void inserir(Paciente paciente) {

        try {

            Connection con = Conexao.conectar();

            String sql =
                    "INSERT INTO paciente " +
                            "(nome, idade, endereco, telefone, regiao, escolaridade) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            stmt.setString(1, paciente.getNome());
            stmt.setInt(2, paciente.getIdade());
            stmt.setString(3, paciente.getEndereco());
            stmt.setString(4, paciente.getTelefone());
            stmt.setString(5, paciente.getRegiao());
            stmt.setString(6, paciente.getEscolaridade());

            stmt.executeUpdate();

            System.out.println("Paciente salvo no banco!");

            con.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
    public static void listar() {

        try {

            Connection con = Conexao.conectar();

            String sql = "SELECT * FROM paciente";

            PreparedStatement stmt =
                    con.prepareStatement(sql);

            var rs = stmt.executeQuery();

            System.out.println("\n=== PACIENTES NO BANCO ===");

            while (rs.next()) {

                System.out.println("----------------------");
                System.out.println("ID: " +
                        rs.getInt("id_paciente"));

                System.out.println("Nome: " +
                        rs.getString("nome"));

                System.out.println("Idade: " +
                        rs.getInt("idade"));

                System.out.println("Região: " +
                        rs.getString("regiao"));

                System.out.println("Escolaridade: " +
                        rs.getString("escolaridade"));
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

}

