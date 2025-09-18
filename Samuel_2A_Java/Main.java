import java.util.List;

public class Main {

    public static void main(String[] args){
        Aluno jose = new Aluno("José", "123.456.789-43", 15, "JG-3456", "zezinho@gmail.com");
        Escola escola1 = new Escola(123445, "Santa MAria", "Rua Rio Azul");
        jose.setEscola_origem(escola1);

        List<Aluno> alunosEscola1 = escola1.getAlunos();
        alunosEscola1.add(jose);


    }
}