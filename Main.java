import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Funcionario[] funcionarios = {
                new Funcionario("Carlos", 3500.0),
                new Funcionario("Ana", 4200.0),
                new Funcionario("Beatriz", 2800.0),
                new Funcionario("Daniel", 5000.0),
                new Funcionario("Eduardo", 3100.0)
        };

        System.out.println("=== Funcionários em ordem crescente de salário ===");
        Funcionario.ordenarSalarioCrescente(funcionarios);
        System.out.println(Arrays.toString(funcionarios));

        System.out.println("=== Funcionários em ordem decrescente de salário ===");
        Funcionario.ordenarSalarioDecrescente(funcionarios);
        System.out.println(Arrays.toString(funcionarios));

        System.out.println("=== Funcionários em ordem alfabética ===");
        Funcionario.ordenarPorNome(funcionarios);
        System.out.println(Arrays.toString(funcionarios));

    }
}