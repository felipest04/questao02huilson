import java.math.BigDecimal;

public class SimulacaoResgate {

    public static void main(String[] args) {
        int idTransacao = 1;
        String descricaoTransacao = "Compra de Equipamento";
        BigDecimal valorTransacao = new BigDecimal("1500.75");

        TransacaoFinanceira transacao = new TransacaoFinanceira(idTransacao, descricaoTransacao, valorTransacao);

        System.out.println("ID da Transação: " + transacao.getId());
        System.out.println("Descrição: " + transacao.getDescricao());
        System.out.println("Valor: " + transacao.getValor().toString());
    }
}
