public class Funcionario {
    String nome;
    double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Salário: R$ " + salario;
    }

    // Ordenar por salário crescente com Insertion Sort
    public static void ordenarSalarioCrescente(Funcionario[] funcionarios) {
        for (int i = 1; i < funcionarios.length; i++) {
            Funcionario key = funcionarios[i];
            int j = i - 1;
            while (j >= 0 && funcionarios[j].salario > key.salario) {
                funcionarios[j + 1] = funcionarios[j];
                j--;
            }
            funcionarios[j + 1] = key;
        }
    }

    // Ordenar por salário decrescente com Insertion Sort
    public static void ordenarSalarioDecrescente(Funcionario[] funcionarios) {
        for (int i = 1; i < funcionarios.length; i++) {
            Funcionario key = funcionarios[i];
            int j = i - 1;
            while (j >= 0 && funcionarios[j].salario < key.salario) {
                funcionarios[j + 1] = funcionarios[j];
                j--;
            }
            funcionarios[j + 1] = key;
        }
    }

    // Ordenar por nome em ordem alfabética com Insertion Sort
    public static void ordenarPorNome(Funcionario[] funcionarios) {
        for (int i = 1; i < funcionarios.length; i++) {
            Funcionario key = funcionarios[i];
            int j = i - 1;
            while (j >= 0 && funcionarios[j].nome.compareToIgnoreCase(key.nome) > 0) {
                funcionarios[j + 1] = funcionarios[j];
                j--;
            }
            funcionarios[j + 1] = key;
        }
    }
}
