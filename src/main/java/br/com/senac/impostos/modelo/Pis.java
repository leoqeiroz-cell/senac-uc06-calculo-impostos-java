package br.com.senac.impostos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Contribuição para o Programa de Integração Social (PIS).
 */
public final class Pis implements Imposto {

    private static final BigDecimal ALIQUOTA = new BigDecimal("0.0165");
    private BigDecimal totalDebito;
    private BigDecimal totalCredito;

    public Pis(BigDecimal totalDebito, BigDecimal totalCredito) {
        setTotalDebito(totalDebito);
        setTotalCredito(totalCredito);
    }

    @Override
    public String getDescricao() {
        return "PIS";
    }

    @Override
    public BigDecimal calcularImposto() {
        BigDecimal baseCalculo = totalDebito.subtract(totalCredito);
        return baseCalculo.multiply(ALIQUOTA).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getTotalDebito() {
        return totalDebito;
    }

    public void setTotalDebito(BigDecimal totalDebito) {
        this.totalDebito = valorNaoNegativo(totalDebito, "total de débito");
    }

    public BigDecimal getTotalCredito() {
        return totalCredito;
    }

    public void setTotalCredito(BigDecimal totalCredito) {
        this.totalCredito = valorNaoNegativo(totalCredito, "total de crédito");
    }

    private BigDecimal valorNaoNegativo(BigDecimal valor, String campo) {
        Objects.requireNonNull(valor, "O " + campo + " é obrigatório.");
        if (valor.signum() < 0) {
            throw new IllegalArgumentException("O " + campo + " não pode ser negativo.");
        }
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
