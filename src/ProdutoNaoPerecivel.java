public class ProdutoNaoPerecivel extends Produto {

	/**
     * Construtor completo.
     * @param desc Descrição do produto (mínimo de 3 caracteres)
     * @param precoCusto Preço do produto (mínimo 0.01)
     * @param margemLucro Margem de lucro (mínimo 0.01)
     */
	public ProdutoNaoPerecivel(String desc, double precoCusto, double margemLucro) {
		super(desc, precoCusto, margemLucro);
	}

	/**
     * Construtor sem margem de lucro - considera o valor padrão de margem de lucro.
     * @param desc Descrição do produto (mínimo de 3 caracteres)
     * @param precoCusto Preço do produto (mínimo 0.01)
     */
	public ProdutoNaoPerecivel(String desc, double precoCusto) {
		super(desc, precoCusto);
	}

	/**
     * Produto não perecível: valor de venda simples, sem regras de validade ou desconto.
     * @return Valor de venda do produto (double, positivo)
     */
	@Override
	public double valorVenda() {
		return (precoCusto * (1.0 + margemLucro));
	}
}