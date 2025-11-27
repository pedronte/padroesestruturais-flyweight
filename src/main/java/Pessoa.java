import java.util.ArrayList;
import java.util.List;

public class Pessoa {

    private String nome;
    private List<Telefone> telefones = new ArrayList<>();

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void adicionarTelefone(String codigoPais, String nomePais, String numero) {
        CodigoPais pais = CodigoPaisFactory.getCodigoPais(codigoPais, nomePais);
        Telefone telefone = new Telefone(pais, numero);
        telefones.add(telefone);
    }

    public List<String> obterTelefones() {
        List<String> saida = new ArrayList<>();
        for (Telefone telefone : this.telefones) {
            saida.add(telefone.obterTelefone());
        }
        return saida;
    }
}