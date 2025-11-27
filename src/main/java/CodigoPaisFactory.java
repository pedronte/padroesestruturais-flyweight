import java.util.HashMap;
import java.util.Map;

public class CodigoPaisFactory {

    private static Map<String, CodigoPais> codigos = new HashMap<>();

    public static CodigoPais getCodigoPais(String codigo, String nome) {
        CodigoPais codigoPais = codigos.get(codigo);

        if (codigoPais == null) {
            codigoPais = new CodigoPais(codigo, nome);
            codigos.put(codigo, codigoPais);
        }

        return codigoPais;
    }

    public static int getTotalCodigosPais() {
        return codigos.size();
    }
}