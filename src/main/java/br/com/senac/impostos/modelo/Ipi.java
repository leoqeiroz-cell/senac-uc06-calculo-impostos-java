package br.com.senac.impostos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Imposto sobre Produtos Industrializados (IPI).
 */
public final class Ipi implements Imposto {

    private BigDecimal aliquotaPercentual;
    private BigDecimal valorProduto;
    private BigDecimal frete;
    private BigDecimal seguro;
    private BigDecimal outrasDespesas;

    public Ipi(
            BigDecimal aliquotaPercentual,
            BigDecimal valorProduto,
            BigDecimal frete,
            BigDecimal seguro,
            BigDecimal outrasDespesas) {
        setAliquotaPercentual(aliquotaPercentual);
        setValorProduto(valorProduto);
        setFrete(frete);
        setSeguro(seguro);
        setOutrasDespesas(outrasDespesas);
    }

    @Override
    public String getDescricao() {
        return "IPI";
    }

    public BigDecimal calcularBaseCalculo() {
        return valorProduto.add(frete).add(seguro).add(outrasDespesas);
    }

    @Override
    public BigDecimal calcularImposto() {
        BigDecimal aliquotaDecimal = aliquotaPercentual.divide(
                new BigDecimal("100"), 10, RoundingMode.HALF_UP);
        return calcularBaseCalculo()
                .multiply(aliquotaDecimal)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getAliquotaPercentual() {
        return aliquotaPercentual;
    }

    public void setAliquotaPercentual(BigDecimal aliquotaPercentual) {
        Objects.requireNonNull(aliquotaPercentual, "A alíquota é obrigatória.");
        if (aliquotaPercentual.signum() < 0
                || aliquotaPercentual.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("A alíquota deve estar entre 0 e 100.");
        }
        this.aliquotaPercentual = aliquotaPercentual;
    }

    public BigDecimal getValorProduto() {
        return valorProduto;
    }

    public void setValorProduto(BigDecimal valorProduto) {
        Objects.requireNonNull(valorProduto, "O valor do produto é obrigatório.");
        if (valorProduto.signum() <= 0) {
            throw new IllegalArgumentException("O valor do produto deve ser maior que zero.");
        }
        this.valorProduto = moeda(valorProduto);
    }

    public BigDecimal getFrete() {
        return frete;
    }

    public void setFrete(BigDecimal frete) {
        this.frete = valorNaoNegativo(frete, "frete");
    }

    public BigDecimal getSeguro() {
        return seguro;
    }

    public void setSeguro(BigDecimal seguro) {
        this.seguro = valorNaoNegativo(seguro, "seguro");
    }

    public BigDecimal getOutrasDespesas() {
        return outrasDespesas;
    }

    public void setOutrasDespesas(BigDecimal outrasDespesas) {
        this.outrasDespesas = valorNaoNegativo(outrasDespesas, "outras despesas");
    }

    private BigDecimal valorNaoNegativo(BigDecimal valor, String campo) {
        Objects.requireNonNull(valor, "O valor de " + campo + " é obrigatório.");
        if (valor.signum() < 0) {
            throw new IllegalArgumentException("O valor de " + campo + " não pode ser negativo.");
        }
        return moeda(valor);
    }

    private BigDecimal moeda(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
