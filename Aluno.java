public class Aluno {

    public String nome;
    private int idade;
    protected String matricula;

        public Aluno(String nome, String matricula){
            this.nome = nome;
            this.matricula = matricula;
        }
        public void exibirDados(){
            System.out.println("Nome do aluno: " + nome + "\nMatricula do aluno: " + matricula);
        }
        private void validarIdade(){
            if(idade < 0 ){
                System.out.println("Idade válida! ");
                return;
            }
            else{
                System.out.println("Erro! Idade invávila!");
                return;
        }  
    }
        public int getIdade() {
        return idade;
    }
        public void setIdade(int idade) {
        this.idade = idade;
    }
}