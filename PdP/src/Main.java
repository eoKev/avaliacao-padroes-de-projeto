public class Main {

    private static void executarQuestao(String titulo, Runnable questao) {
        System.out.println("-------------[" + titulo + "]-------------");
        questao.run();
        System.out.println("---------------------------------------");
        System.out.println("=======================================");
    }

    public static void main(String[] args) {
        executarQuestao("Questão 1", Questao1::executar);
        executarQuestao("Questão 2", Questao2::executar);
        executarQuestao("Questão 3", Questao3::executar);
        executarQuestao("Questão 4", Questao4::executar);
        executarQuestao("Questão 5", Questao5::executar);
    }
}
