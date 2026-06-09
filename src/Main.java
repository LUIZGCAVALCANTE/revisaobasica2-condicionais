void main() {

    Scanner sc = new Scanner (System.in);

    System.out.println("Seja bem vindo ao sistema de analise ");





    System.out.println("Digite seu nome completo ");

    String nome = sc.nextLine();


    System.out.println("Olá : "+nome+"! Seja bem vindo");

    System.out.println("Digite o valor total de entrada");

    double entrada = sc.nextDouble();

    System.out.println("Digite o valor total do veiculo");

    double veiculo = sc.nextDouble();

    double vtotal = (veiculo - entrada);
    System.out.println("Valor total do financiamento do veiculo será de: " +vtotal);
    System.out.println("A taxa máxima nao pode ser menor que 1% e nem maior que 9%");

    double taxai = sc.nextDouble();
    double taxaf = (taxai / 100);
    double taxad =(taxaf * vtotal);

    System.out.println("Digite a taxa de juros a ser aplicada no financiamento: ");
    System.out.println("A  taxa de juros a ser aplicada é de :  "+taxai);

    System.out.println("Digite em quantas vezes será feito o financiamento");
    int parcela = sc.nextInt();
    double parcelaf = (vtotal / parcela) + (taxad) ;
    System.out.println("A parcela final do financiamento é de : " + parcelaf);
    System.out.println("Digite quanto tempo será dado de prazo para o primeiro pagamento");



   String car ;
    System.out.println("Digite 1 para 90 dias,");
    System.out.println("Digite 2 para 60 dias,");
    System.out.println("Digite 3 para 120 dias,");

    int value = sc.nextInt();
    switch(value) {
       case 1:
           car = "90 dias de carencia";
           break;
       case 2:
           car = "60 dias de carencia";
           break;
       case 3:
           car = "120 dias de carencia";
           break;
       default :
           car = "Primeiro pagamento em 30 dias";
           break;
   }

    System.out.println("Deseja realmente aprovar essa proposta?");
    System.out.println("DIGITE sim para aprovar");
    System.out.println("DIGITE nao para reprovar");


    String aprovar = sc.next();
    if (aprovar!= null && ("sim".equalsIgnoreCase(aprovar.trim()))||  "s".equalsIgnoreCase(aprovar.trim()) ) {

        System.out.println("Proposta aprovada com sucersso");

    }else
               System.out.println("Proposta reprovada conforme a solicitação");


    sc.close();

}
