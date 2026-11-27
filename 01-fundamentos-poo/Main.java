public class Main {
    public static void main(String[] args) {
        String aluno = "Daniel";
        int aulasConcluidas = 0;
        int aulasTotais = 18;

        String[] fasesDoCurso = {
                "Fundamentos e POO",
                "Java Intermediário",
                "JVM e Memória",
                "Spring Boot e Cloud"
        };

        System.out.println("Aluno: " + aluno);
        System.out.println("Fase atual: " + fasesDoCurso[0]);
        System.out.println("Total de fases planejadas: " + fasesDoCurso.length);

        if (aulasConcluidas == aulasTotais) {
            System.out.println("Status: Curso 100% concluído!");
        } else if (aulasConcluidas > 0) {
            System.out.println("Status: Em andamento (" + aulasConcluidas + " de " + aulasTotais + " aulas).");
        } else {
            System.out.println("Status: Curso ainda não iniciado.");
        }
    }
}