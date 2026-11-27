public class Main {
    public static void main(String[] args) {
        String[] fasesDoCurso = {
                "Fundamentos e POO",
                "Java Intermediário",
                "JVM e Memória",
                "Spring Boot e Cloud"
        };

        System.out.println("=== Roadmap do Curso ===");
        for (int i = 0; i < fasesDoCurso.length; i++) {
            System.out.println("Fase " + (i + 1) + ": " + fasesDoCurso[i]);
        }

        System.out.println("\n=== Simulação de Progresso ===");
        int aula = 1;
        int totalAulas = 18;

        while (aula <= 3) {
            // Multiplicamos por 100.0 (double) para não perder as casas decimais na divisão inteira
            double percentualExato = (aula * 100.0) / totalAulas;
            int percentualInteiro = (int) percentualExato; // Casting explícito para int

            System.out.println("Aula " + aula + " concluída -> " + percentualInteiro + "% do curso");
            aula++;
        }
    }
}