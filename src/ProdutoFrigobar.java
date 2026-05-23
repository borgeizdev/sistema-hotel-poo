public class ProdutoFrigobar {

    private String nomeProduto;
    private double preco;
    private int quantidade;

    public ProdutoFrigobar(){

    }

    public ProdutoFrigobar(String nomeProduto, double preco){

        this.nomeProduto = nomeProduto;
        this.preco = preco;

    }

    public ProdutoFrigobar(String nomeProduto, double preco, int quantidade){

        this.nomeProduto = nomeProduto;
        this.preco = preco;
        this.quantidade = quantidade;

    }

    public String getNomeProduto(){
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto){
        this.nomeProduto = nomeProduto;
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

    public int getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }

    public double calcularTotal(int quantidadeConsumida){

        return preco * quantidadeConsumida;

    }

    public String exibirProduto(){

        return "Produto: " + nomeProduto +
                " | Preco: R$ " + preco +
                " | Quantidade: " + quantidade;

    }

}