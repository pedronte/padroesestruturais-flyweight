public class Telefone {

    private CodigoPais codigoPais;
    private String numero;

    public Telefone(CodigoPais codigoPais, String numero) {
        this.codigoPais = codigoPais;
        this.numero = numero;
    }

    public CodigoPais getCodigoPais() {
        return codigoPais;
    }

    public void setCodigoPais(CodigoPais codigoPais) {
        this.codigoPais = codigoPais;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String obterTelefone() {
        return "Telefone{codigoPais='" + codigoPais.getCodigo() +
                "', nomePais='" + codigoPais.getNome() +
                "', numero='" + numero + "'}";
    }
}