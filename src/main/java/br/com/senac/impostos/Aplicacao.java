package br.com.senac.impostos;

import br.com.senac.impostos.modelo.Imposto;
import br.com.senac.impostos.modelo.Ipi;
import br.com.senac.impostos.modelo.Pagamentos;
import br.com.senac.impostos.modelo.Pis;
import br.com.senac.impostos.util.EntradaConsole;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

/**
 * Ponto de entrada do módulo contábil.
 */
public final class Aplicacao {

    private Aplicacao() {
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            EntradaConsole entrada = new EntradaConsole(scanner);

            System.out.println("=== SISTEMA DE CÁLCULO DE IMPOSTOS ===");
            Pagamentos pagamentos = new Pagamentos(
                    entrada.lerTexto("Nome da empresa: "));

            cadastrarImpostos(entrada, pagamentos);
            exibirResumo(pagamentos);
        }
    }

    private static void cadastrarImpostos(
            EntradaConsole entrada,
            Pagamentos pagamentos) {
        while (true) {
            String tipo = entrada.lerTexto(
                    "\nInforme o imposto [PIS | IPI] ou digite PARE: ")
                    .toLowerCase(Locale.ROOT);

            switch (tipo) {
                case "pis" -> pagamentos.adicionarImposto(criarPis(entrada));
                case "ipi" -> pagamentos.adicionarImposto(criarIpi(entrada));
                case "pare" -> {
                    return;
                }
                default -> System.out.println(
                        "Tipo inválido. Digite PIS, IPI ou PARE.");
            }
        }
    }

    private static Pis criarPis(EntradaConsole entrada) {
        System.out.println("--- Cadastro de PIS ---");
        BigDecimal debito = entrada.lerDecimal(
                "Total de débito: R$ ",
                valor -> valor.signum() >= 0,
                "O débito não pode ser negativo.");
        BigDecimal credito = entrada.lerDecimal(
                "Total de crédito: R$ ",
                valor -> valor.signum() >= 0,
                "O crédito não pode ser negativo.");
        return new Pis(debito, credito);
    }

    private static Ipi criarIpi(EntradaConsole entrada) {
        System.out.println("--- Cadastro de IPI ---");
        BigDecimal valorProduto = entrada.lerDecimal(
                "Valor do produto: R$ ",
                valor -> valor.signum() > 0,
                "O valor do produto deve ser maior que zero.");
        BigDecimal frete = lerValorNaoNegativo(entrada, "Frete: R$ ");
        BigDecimal seguro = lerValorNaoNegativo(entrada, "Seguro: R$ ");
        BigDecimal outrasDespesas = lerValorNaoNegativo(
                entrada, "Outras despesas: R$ ");
        BigDecimal aliquota = entrada.lerDecimal(
                "Alíquota (%): ",
                valor -> valor.signum() >= 0
                        && valor.compareTo(new BigDecimal("100")) <= 0,
                "A alíquota deve estar entre 0 e 100.");
        return new Ipi(aliquota, valorProduto, frete, seguro, outrasDespesas);
    }

    private static BigDecimal lerValorNaoNegativo(
            EntradaConsole entrada,
            String mensagem) {
        return entrada.lerDecimal(
                mensagem,
                valor -> valor.signum() >= 0,
                "O valor não pode ser negativo.");
    }

    private static void exibirResumo(Pagamentos pagamentos) {
        System.out.println("\n==================================================");
        System.out.println("RESUMO DE IMPOSTOS - " + pagamentos.getNomeEmpresa());
        System.out.println("==================================================");

        if (pagamentos.getImpostos().isEmpty()) {
            System.out.println("Nenhum imposto foi cadastrado.");
            return;
        }

        int numero = 1;
        for (Imposto imposto : pagamentos.getImpostos()) {
            System.out.printf(
                    "%d. %s: R$ %s%n",
                    numero++,
                    imposto.getDescricao(),
                    imposto.calcularImposto().toPlainString());
        }

        System.out.println("--------------------------------------------------");
        System.out.println(
                "Total de impostos: R$ "
                        + pagamentos.calcularTotalImpostos().toPlainString());
    }
}
