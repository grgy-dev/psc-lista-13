public class TesteHeranca {
    public static void main(String[] args) {

        Pessoa p = new Pessoa("João Silva", "123.456.789-10", 30);

        Funcionario f = new Funcionario("Maria Souza", "987.654.321-00", 28, 3500, "Analista");

        Gerente g = new Gerente("Carlos Lima", "111.222.333-44", 40, 8000, "Gerente", "TI");

        System.out.println("\n--- Dados da Pessoa ---");
        p.exibirDadosBasicos();

        System.out.println("\n--- Dados do Funcionário ---");
        f.exibirDadosBasicos();
        System.out.println("Salário Anual: R$ " + f.calcularSalarioAnual());

        System.out.println("\n--- Dados do Gerente ---");
        g.exibirDadosBasicos();
        System.out.println("Salário Anual: R$ " + g.calcularSalarioAnual());
    }
}
