import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.text.DecimalFormat;


public class Principal {

    public static void main(String[] args) {

        // --- 3.1 – Inserir todos os funcionários ---
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        // --- 3.2 – Remover o funcionário “João” da lista ---
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        System.out.println("--- 3.3 – Lista de Funcionários (após remoção do João) ---");
        // --- 3.3 – Imprimir todos os funcionários com formatação ---
        // A formatação já está no método toString() da classe Funcionario
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }

        // --- 3.4 – Aumentar o salário dos funcionários em 10% ---
        BigDecimal aumento = new BigDecimal("0.10");
        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(BigDecimal.ONE.add(aumento));
            f.setSalario(novoSalario);
        }
        
        System.out.println("\n--- Lista de Funcionários com 10% de aumento ---");
        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }


        // --- 3.5 – Agrupar os funcionários por função em um MAP ---
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // --- 3.6 – Imprimir os funcionários, agrupados por função ---
        System.out.println("\n--- 3.6 – Funcionários Agrupados por Função ---");
        for (Map.Entry<String, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println("Função: " + entry.getKey());
            for (Funcionario f : entry.getValue()) {
                System.out.println("  " + f);
            }
        }

        // --- 3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12 ---
        System.out.println("\n--- 3.8 – Aniversariantes do Mês 10 e 12 ---");
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println(f);
            }
        }

        // --- 3.9 – Imprimir o funcionário com a maior idade ---
        System.out.println("\n--- 3.9 – Funcionário com Maior Idade ---");
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElse(null);

        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + idade + " anos");
        }

        // --- 3.10 – Imprimir a lista de funcionários por ordem alfabética ---
        System.out.println("\n--- 3.10 – Lista de Funcionários em Ordem Alfabética ---");
        funcionarios.stream()
                .sorted(Comparator.comparing(Pessoa::getNome))
                .forEach(System.out::println);

        // --- 3.11 – Imprimir o total dos salários dos funcionários ---
        System.out.println("\n--- 3.11 – Total dos Salários ---");
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        DecimalFormat formatterTotal = new DecimalFormat("#,##0.00");
        System.out.println("Total dos salários: R$ " + formatterTotal.format(totalSalarios));

        // --- 3.12 – Imprimir quantos salários mínimos ganha cada funcionário ---
        System.out.println("\n--- 3.12 – Salários em Relação ao Salário Mínimo ---");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        for (Funcionario f : funcionarios) {
            BigDecimal salariosMinimos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + salariosMinimos + " salários mínimos.");
        }
    }
}