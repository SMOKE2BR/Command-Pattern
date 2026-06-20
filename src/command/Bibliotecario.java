package command;

import java.util.ArrayList;
import java.util.List;

public class Bibliotecario {
    private List<Comando> historico = new ArrayList<>();

    public void executarComando(Comando comando) {
        comando.executar();
        historico.add(comando);
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            Comando ultimo = historico.remove(historico.size() - 1);
            ultimo.desfazer();
        } else {
            System.out.println("Nenhum comando para desfazer.");
        }
    }
}
