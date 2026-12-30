package br.com.alfaiataria.erro;

public class EstoqueInsuficienteException extends RegraDeNegocioException {
    public EstoqueInsuficienteException(String sku) {
        super("Estoque insuficiente para o SKU: " + sku);
    }
}