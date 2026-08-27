public class App {
    public static void main(String[] args) throws Exception {
        Tela tela = new Tela();
        BoletimAluno bo = new BoletimAluno();
        bo.aluno = new Aluno();

        tela.escrever("-- PROGRAMA DA MÉDIA --\n");
        bo.aluno.nota1 = tela.pedirNota("Informe a primeira nota:");
        bo.aluno.nota2 = tela.pedirNota("Informe a segunda nota:");
        bo.aluno.nota3 = tela.pedirNota("Informe a terceira nota:");
        bo.calcularBoletim();

        tela.apresentarRespostas(bo.getMedia(), bo.getSituacao());

    }
}
