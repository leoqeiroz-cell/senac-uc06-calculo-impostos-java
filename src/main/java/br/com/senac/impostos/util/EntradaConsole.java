package br.com.senac.impostos.util;

import java.math.BigDecimal;
import java.util.Scanner;
import java.util.function.Predicate;

/**
 * Centraliza a leitura e a validação das entradas do usuário.
 */
public final class EntradaConsole {

    private final Scanner scanner;

    public EntradaConsole(Scanner scanner) {
        this.scanner = scanner;
    }

    public String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Entrada inválida. Informe um texto não vazio.");
        }
    }

    public BigDecimal lerDecimal(
            String mensagem,
            Predicate<BigDecimal> regra,
            String orientacao) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                BigDecimal valor = new BigDecimal(entrada);
                if (regra.test(valor)) {
                    return valor;
                }
            } catch (NumberFormatException excecao) {
                // A mensagem padronizada abaixo orienta uma nova tentativa.
            }
            System.out.println("Entrada inválida. " + orientacao);
        }
    }
}
