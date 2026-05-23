public class Quarto {

    private int numero;
    private boolean ocupado;
    private Hospede hospede;
    private double valorConsumido;

    public Quarto(){

    }

    public Quarto(int numero){

        this.numero = numero;

    }

    public Quarto(int numero, boolean ocupado,
                  Hospede hospede, double valorConsumido){

        this.numero = numero;
        this.ocupado = ocupado;
        this.hospede = hospede;
        this.valorConsumido = valorConsumido;

    }

    public int getNumero(){
        return numero;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public boolean isOcupado(){
        return ocupado;
    }

    public void setOcupado(boolean ocupado){
        this.ocupado = ocupado;
    }

    public Hospede getHospede(){
        return hospede;
    }

    public void setHospede(Hospede hospede){
        this.hospede = hospede;
    }

    public double getValorConsumido(){
        return valorConsumido;
    }

    public void setValorConsumido(double valorConsumido){
        this.valorConsumido = valorConsumido;
    }

    public void reservarQuarto(Hospede hospede){

        this.hospede = hospede;

        this.ocupado = true;

    }

    public void cancelarReserva(){

        hospede = null;

        ocupado = false;

        valorConsumido = 0;

    }

    public void consultarHospede(){

        if(hospede != null){

            hospede.exibirDados();

        }

    }

    public void adicionarConsumo(double valor){

        valorConsumido += valor;

    }

    public void exibirResumo(){

        System.out.println("Quarto: " + numero);

        if(ocupado){

            System.out.println("Hospede: " +
                    hospede.getNome());

            System.out.println("Valor consumido: R$ " +
                    valorConsumido);

        }else{

            System.out.println("Quarto vazio.");

        }

    }

}