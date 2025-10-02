/*
Utilizado o padrão Observer pois permite que os leitores (observadores)
se inscrevam em tópicos (sujeitos) e recebam notificações automáticas quando
uma nova notícia é publicada sem que seja necessário gerenciar manualmente cada leitor inscrito.
*/

import java.util.ArrayList;
import java.util.List;

interface MeuLeitor {
    void receber(String topico, String noticia);
}

class LeitorAluno implements MeuLeitor {
    private String nome;

    public LeitorAluno(String nome) {
        this.nome = nome;
    }

    @Override
    public void receber(String topico, String noticia) {
        System.out.println(nome + " recebeu notícia de " + topico + ": " + noticia);
    }
}

interface MeuTopico {
    void inscrever(MeuLeitor leitor);
    void remover(MeuLeitor leitor);
    void notificar(String noticia);
}

class TopicoAluno implements MeuTopico {
    private String nome;
    private List<MeuLeitor> leitores = new ArrayList<>();

    public TopicoAluno(String nome) {
        this.nome = nome;
    }

    @Override
    public void inscrever(MeuLeitor leitor) {
        leitores.add(leitor);
    }

    @Override
    public void remover(MeuLeitor leitor) {
        leitores.remove(leitor);
    }

    @Override
    public void notificar(String noticia) {
        for (MeuLeitor leitor : leitores) {
            leitor.receber(nome, noticia);
        }
    }

    public void publicar(String noticia) {
        System.out.println("\nNova notícia publicada em " + nome + ": " + noticia);
        notificar(noticia);
    }
}

public class Questao3 {
    public static void executar() {
        TopicoAluno politica = new TopicoAluno("Política");
        TopicoAluno esportes = new TopicoAluno("Esportes");
        TopicoAluno tecnologia = new TopicoAluno("Tecnologia");

        LeitorAluno l1 = new LeitorAluno("Leitor 1");
        LeitorAluno l2 = new LeitorAluno("Leitor 2");

        politica.inscrever(l1);
        politica.inscrever(l2);
        esportes.inscrever(l2);
        tecnologia.inscrever(l1);

        politica.publicar("Ex presidente é condenado!");
        esportes.publicar("Brasil é classificado para copa de 2026");
        tecnologia.publicar("Samsung explode no bolso de usuário (de novo).");
    }
}
