public class Aplicacao {

    private int idPaciente;
    private int idVacina;
    private String dataAplicacao;
    private int dose;

    public Aplicacao(
            int idPaciente,
            int idVacina,
            String dataAplicacao,
            int dose) {

        this.idPaciente = idPaciente;
        this.idVacina = idVacina;
        this.dataAplicacao = dataAplicacao;
        this.dose = dose;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public int getIdVacina() {
        return idVacina;
    }

    public String getDataAplicacao() {
        return dataAplicacao;
    }

    public int getDose() {
        return dose;
    }
}
