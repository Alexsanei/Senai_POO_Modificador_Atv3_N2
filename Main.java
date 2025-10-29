public class Main {
    public static void main(String[] args) {
        
        Aluno aluno1 = new Aluno("Alex", "102030");
        Aluno aluno2 = new Aluno("Larissa", "405060");

        aluno1.exibirDados();
        aluno1.setIdade(28);
        
        System.out.println();

        aluno2.exibirDados();
        aluno2.setIdade(30);
    }
}