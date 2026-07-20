package br.com.senac.impostos.modelo;

import java.math.BigDecimal;

/**
 * Contrato comum a todos os impostos processados pelo módulo contábil.
 *
 * <p>Novos impostos podem ser adicionados ao sistema por meio da implementação
 * desta interface, sem alterar a classe Pagamentos.</p>
 */
public interface Imposto {

    /**
     * Retorna a identificação legível do imposto.
     *
     * @return descrição do imposto
     */
    String getDescricao();

    /**
     * Calcula o valor devido segundo a regra do imposto concreto.
     *
     * @return valor do imposto com duas casas decimais
     */
    BigDecimal calcularImposto();
}
