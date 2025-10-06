/**
 * Questão 3 
 * Padrão de projeto: Observer
 * 
 * Justificativa:
 * O Observer é bom porque o site não precisa ficar controlando "quem está inscrito".
 * Cada leitor se inscreve no tópico que quer, e quando sai notícia nova, todos recebem.
 */

import java.util.ArrayList;
import java.util.List;

// Interface Observer (quem recebe notificações)
interface Leitor {
    void atualizar(String topico, String noticia);
}

// Implementação concreta de leitor
class LeitorConcreto implements Leitor {
    private String nome;

    public LeitorConcreto(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String topico, String noticia) {
        System.out.println("[" + nome + "] recebeu notícia em " + topico + ": " + noticia);
    }
}

// Subject (tópico de notícias)
class TopicoNoticias {
    private String nomeTopico;
    private List<Leitor> leitores = new ArrayList<>();

    public TopicoNoticias(String nomeTopico) {
        this.nomeTopico = nomeTopico;
    }

    // Inscrever leitor
    public void inscrever(Leitor leitor) {
        leitores.add(leitor);
    }

    // Cancelar inscrição
    public void desinscrever(Leitor leitor) {
        leitores.remove(leitor);
    }

    // Publicar notícia (notifica todos os inscritos)
    public void publicarNoticia(String noticia) {
        System.out.println("\n>>> Nova notícia publicada em " + nomeTopico + "!");
        for (Leitor leitor : leitores) {
            leitor.atualizar(nomeTopico, noticia);
        }
    }
}

// Classe principal (cliente)
public class Questao3 {
    public static void main(String[] args) {
        // Criando tópicos
        TopicoNoticias politica = new TopicoNoticias("Política");
        TopicoNoticias esportes = new TopicoNoticias("Esportes");
        TopicoNoticias tecnologia = new TopicoNoticias("Tecnologia");

        // Criando leitores
        Leitor lucas = new LeitorConcreto("Lucas");
        Leitor maria = new LeitorConcreto("Maria");
        Leitor joao = new LeitorConcreto("João");

        // Inscrições
        politica.inscrever(lucas);
        politica.inscrever(maria);

        esportes.inscrever(joao);
        esportes.inscrever(lucas);

        tecnologia.inscrever(maria);

        // Publicando notícias
        politica.publicarNoticia("Novo projeto de lei aprovado no congresso.");
        esportes.publicarNoticia("Time X vence o campeonato nacional.");
        tecnologia.publicarNoticia("Nova versão de smartphone lançada.");
    }
}
