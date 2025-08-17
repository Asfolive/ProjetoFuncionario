import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Principal {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Carlos", LocalDate.of(1990, 3, 12), new BigDecimal("2500.00"), "Analista"));
        funcionarios.add(new Funcionario("Marina", LocalDate.of(1985, 11, 25), new BigDecimal("4000.00"), "Diretora"));

        for (Funcionario f : funcionarios) {
            System.out.println(f);
        }
    }
}
