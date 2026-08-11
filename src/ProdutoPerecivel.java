import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ProdutoPerecivel extends Produto {

	private static final double DESCONTO = 0.25;
	private static final int PRAZO_DESCONTO = 7;
	private LocalDate dataDeValidade;

	/**
     * Construtor completo. A data de validade não pode ser anterior ao dia atual.
     * @param desc Descrição do produto (mínimo de 3 caracteres)
     * @param precoCusto Preço do produto (mínimo 0.01)
     * @param margemLucro Margem de lucro (mínimo 0.01)
     * @param validade Data de validade do produto (não pode ser anterior a hoje)
     */
	public ProdutoPerecivel(String desc, double precoCusto, double margemLucro, LocalDate validade) {
		super(desc, precoCusto, margemLucro);

		if (validade.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException(
					"Não é possível cadastrar um produto com data de validade anterior ao dia atual.");
		}
		this.dataDeValidade = validade;
	}

	public LocalDate getDataDeValidade() {
		return dataDeValidade;
	}

	/**
     * Produto perecível: não pode ser vendido se estiver fora da validade.
     * Recebe desconto de 25% quando faltarem 7 dias ou menos para o vencimento.
     * @return Valor de venda do produto (double, positivo)
     */
	@Override
	public double valorVenda() {

		LocalDate hoje = LocalDate.now();

		if (dataDeValidade.isBefore(hoje)) {
			throw new IllegalStateException("Produto fora da data de validade. Venda não permitida.");
		}

		double valor = precoCusto * (1.0 + margemLucro);

		long diasRestantes = ChronoUnit.DAYS.between(hoje, dataDeValidade);
		if (diasRestantes <= PRAZO_DESCONTO) {
			valor -= valor * DESCONTO;
		}

		return valor;
	}

	/**
     * Descrição, em string, do produto perecível, contendo sua descrição, validade e valor de venda.
     * @return String com o formato:
     * NOME: [NOME] (validade: [DATA]): R$ [VALOR DE VENDA]
     */
	@Override
	public String toString() {

		NumberFormat moeda = NumberFormat.getCurrencyInstance();
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		return String.format("NOME: " + getDescricao() + " (validade: " + dataDeValidade.format(fmt) + "): "
				+ moeda.format(valorVenda()));
	}
}