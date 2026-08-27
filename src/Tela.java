import java.util.Scanner;

public class Tela {

     Scanner ler = new Scanner(System.in);

    
    public void escrever(String msg) {
        System.out.println(msg);
    }

    public double pedirNota(String msg) {
        System.out.println(msg);
        double n = ler.nextDouble();
        return n;
    }

    public void apresentarRespostas(double media, String situacao) {
        System.out.println("------");
        System.out.println("Média: " + media);
        System.out.println("Situação: " + situacao);
    }

}