import java.util.Scanner;

public class Hotel {

    private Quarto[] quartos = new Quarto[100];
    private ProdutoFrigobar[] produtosFrigobar = new ProdutoFrigobar[20];

    public Hotel(){

        for(int i = 0; i < quartos.length; i++){

            quartos[i] = new Quarto(i + 1);

        }

        produtosFrigobar[0] = new ProdutoFrigobar("Agua", 5.0, 50);
        produtosFrigobar[1] = new ProdutoFrigobar("Refrigerante", 8.0, 40);
        produtosFrigobar[2] = new ProdutoFrigobar("Chocolate", 12.0, 30);
        produtosFrigobar[3] = new ProdutoFrigobar("Salgadinho", 10.0, 25);

    }

    public Hotel(Quarto[] quartos, ProdutoFrigobar[] produtosFrigobar){

        this.quartos = quartos;
        this.produtosFrigobar = produtosFrigobar;

    }

    public void menu(){

        Scanner sc = new Scanner(System.in);

        int opcao = -1;

        while(opcao != 0){

            System.out.println("\n____________ HOTEL ____________");
            System.out.println("1 - Reservar quarto");
            System.out.println("2 - Cancelar reserva");
            System.out.println("3 - Listar reservas");
            System.out.println("4 - Consultar hospede");
            System.out.println("5 - Editar hospede");
            System.out.println("6 - Listar produtos do frigobar");
            System.out.println("7 - Registrar consumo do frigobar");
            System.out.println("8 - Calcular total do quarto");
            System.out.println("0 - Sair");
            System.out.println("_______________________________");

            opcao = sc.nextInt();

            switch(opcao){

                case 1:
                    reservarQuarto();
                    break;

                case 2:
                    cancelarReserva();
                    break;

                case 3:
                    listarReservas();
                    break;

                case 4:
                    consultarHospede();
                    break;

                case 5:
                    editarHospede();
                    break;

                case 6:
                    listarProdutosFrigobar();
                    break;

                case 7:
                    registrarConsumoFrigobar();
                    break;

                case 8:
                    calcularTotalQuarto();
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida.");

            }

        }

    }

    public void reservarQuarto(){

        Scanner sc = new Scanner(System.in);

        int numeroQuarto;

        do{

            System.out.println("Digite o numero do quarto (1 a 100):");
            numeroQuarto = sc.nextInt();

            if(numeroQuarto <= 0 || numeroQuarto > 100){

                System.out.println("Numero invalido.");

            }

        }while(numeroQuarto <= 0 || numeroQuarto > 100);

        sc.nextLine();

        Quarto quarto = quartos[numeroQuarto - 1];

        if(quarto.isOcupado()){

            System.out.println("Quarto ja esta ocupado.");
            return;

        }

        System.out.println("Digite o nome:");
        String nome = sc.nextLine();

        System.out.println("Digite o email:");
        String email = sc.nextLine();

        System.out.println("Digite o telefone:");
        String telefone = sc.nextLine();

        Hospede hospede = new Hospede(nome, email, telefone);

        quarto.reservarQuarto(hospede);

        System.out.println("Reserva realizada com sucesso.");

    }

    public void cancelarReserva(){

        Scanner sc = new Scanner(System.in);

        int numeroQuarto;

        do{

            System.out.println("Digite o numero do quarto:");
            numeroQuarto = sc.nextInt();

            if(numeroQuarto <= 0 || numeroQuarto > 100){

                System.out.println("Numero invalido.");

            }

        }while(numeroQuarto <= 0 || numeroQuarto > 100);

        Quarto quarto = quartos[numeroQuarto - 1];

        if(!quarto.isOcupado()){

            System.out.println("O quarto nao esta ocupado.");
            return;

        }

        quarto.cancelarReserva();

        System.out.println("Reserva cancelada com sucesso.");

    }

    public void listarReservas(){

        boolean encontrou = false;

        for(int i = 0; i < quartos.length; i++){

            if(quartos[i].isOcupado()){

                encontrou = true;

                quartos[i].exibirResumo();

                System.out.println("----------------------");

            }

        }

        if(!encontrou){

            System.out.println("Nenhuma reserva encontrada.");

        }

    }

    public void consultarHospede(){

        Scanner sc = new Scanner(System.in);

        int numeroQuarto;

        do{

            System.out.println("Digite o numero do quarto:");
            numeroQuarto = sc.nextInt();

            if(numeroQuarto <= 0 || numeroQuarto > 100){

                System.out.println("Numero invalido.");

            }

        }while(numeroQuarto <= 0 || numeroQuarto > 100);

        Quarto quarto = quartos[numeroQuarto - 1];

        if(!quarto.isOcupado()){

            System.out.println("Quarto vazio.");
            return;

        }

        System.out.println("Numero do quarto: " + quarto.getNumero());

        quarto.consultarHospede();

    }

    public void editarHospede(){

        Scanner sc = new Scanner(System.in);

        int numeroQuarto;

        do{

            System.out.println("Digite o numero do quarto:");
            numeroQuarto = sc.nextInt();

            if(numeroQuarto <= 0 || numeroQuarto > 100){

                System.out.println("Numero invalido.");

            }

        }while(numeroQuarto <= 0 || numeroQuarto > 100);

        sc.nextLine();

        Quarto quarto = quartos[numeroQuarto - 1];

        if(!quarto.isOcupado()){

            System.out.println("Quarto vazio.");
            return;

        }

        Hospede hospede = quarto.getHospede();

        System.out.println("Novo nome:");
        hospede.setNome(sc.nextLine());

        System.out.println("Novo email:");
        hospede.setEmail(sc.nextLine());

        System.out.println("Novo telefone:");
        hospede.setTelefone(sc.nextLine());

        System.out.println("Dados atualizados.");

    }

    public void listarProdutosFrigobar(){

        for(int i = 0; i < produtosFrigobar.length; i++){

            if(produtosFrigobar[i] != null){

                System.out.println("Codigo: " + i);

                System.out.println(
                        produtosFrigobar[i].exibirProduto()
                );

                System.out.println("----------------------");

            }

        }

    }

    public void registrarConsumoFrigobar(){

        Scanner sc = new Scanner(System.in);

        int numeroQuarto;

        do{

            System.out.println("Digite o numero do quarto:");
            numeroQuarto = sc.nextInt();

            if(numeroQuarto <= 0 || numeroQuarto > 100){

                System.out.println("Numero invalido.");

            }

        }while(numeroQuarto <= 0 || numeroQuarto > 100);

        Quarto quarto = quartos[numeroQuarto - 1];

        if(!quarto.isOcupado()){

            System.out.println("Quarto vazio.");
            return;

        }

        listarProdutosFrigobar();

        int produtoEscolhido;

        do{

            System.out.println("Escolha o codigo do produto:");
            produtoEscolhido = sc.nextInt();

            if(produtoEscolhido < 0 ||
                    produtoEscolhido >= produtosFrigobar.length ||
                    produtosFrigobar[produtoEscolhido] == null){

                System.out.println("Produto invalido.");

            }

        }while(produtoEscolhido < 0 ||
                produtoEscolhido >= produtosFrigobar.length ||
                produtosFrigobar[produtoEscolhido] == null);

        ProdutoFrigobar produto = produtosFrigobar[produtoEscolhido];

        int quantidade;

        do{

            System.out.println("Quantidade consumida:");
            quantidade = sc.nextInt();

            if(quantidade <= 0){

                System.out.println("Quantidade invalida.");

            }

        }while(quantidade <= 0);

        if(quantidade > produto.getQuantidade()){

            System.out.println("Estoque insuficiente.");
            return;

        }

        ConsumoFrigobar consumo = new ConsumoFrigobar(
                quarto,
                produto,
                quantidade
        );

        consumo.registrarConsumo();

        consumo.exibirConsumo();

    }

    public void calcularTotalQuarto(){

        Scanner sc = new Scanner(System.in);

        int numeroQuarto;

        do{

            System.out.println("Digite o numero do quarto:");
            numeroQuarto = sc.nextInt();

            if(numeroQuarto <= 0 || numeroQuarto > 100){

                System.out.println("Numero invalido.");

            }

        }while(numeroQuarto <= 0 || numeroQuarto > 100);

        Quarto quarto = quartos[numeroQuarto - 1];

        System.out.println("Valor total consumido: R$ " +
                quarto.getValorConsumido());

    }

}