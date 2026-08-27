public class BoletimAluno {
    public Aluno aluno;
    private double media;
    private String situacao;


    public void calcularBoletim(){
        this.calcularMedia();
        this.verificarSituacao();
    }
    
    private void calcularMedia() {
        this.media = (this.aluno.nota1 + this.aluno.nota2 + this.aluno.nota3) / 3;
    }

    private void verificarSituacao() {
        if (this.media >= 6) {
            this.situacao = "Aprovado";
        }
        else {
            this.situacao = "DP";
        }
    }


    public double getMedia() {
        return this.media;
    }

    public String getSituacao() {
        return this.situacao;
    }
}


