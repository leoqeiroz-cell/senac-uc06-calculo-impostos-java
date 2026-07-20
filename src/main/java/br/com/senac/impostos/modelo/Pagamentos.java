package br.com.senac.impostos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Agrega a empresa e sua lista heterogênea de impostos.
 */
public final class Pagamentos {

    private String nomeEmpresa;
    private final List<Imposto> impostos;

    public Pagamentos(String nomeEmpresa) {
        setNomeEmpresa(nomeEmpresa);
        this.impostos = new ArrayList<>();
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        if (nomeEmpresa == null || nomeEmpresa.isBlank()) {
            throw new IllegalArgumentException("O nome da empresa é obrigatório.");
        }
        this.nomeEmpresa = nomeEmpresa.trim();
    }

    /**
     * Retorna uma cópia não modificável da lista, preservando o encapsulamento.
     */
    public List<Imposto> getImpostos() {
        return List.copyOf(impostos);
    }

    /**
     * Substitui os impostos preservando a lista interna encapsulada.
     *
     * @param impostos nova coleção de impostos
     */
    public void setImpostos(List<Imposto> impostos) {
        Objects.requireNonNull(impostos, "A lista de impostos é obrigatória.");
        this.impostos.clear();
        impostos.forEach(this::adicionarImposto);
    }

    public void adicionarImposto(Imposto imposto) {
        impostos.add(Objects.requireNonNull(imposto, "O imposto é obrigatório."));
    }

    public BigDecimal calcularTotalImpostos() {
        return impostos.stream()
                .map(Imposto::calcularImposto)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
