



import java.util.Scanner;

public class Teatro {

public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("1 - Teatro");
            System.out.println("2 - Menu de Exercícios");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1: 
                     sistemaTeatro(sc);
                     break;

                case 2:
                    menuEx(sc);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
// menu de exercicios

    public static void menuEx(Scanner sc) {

    String[] titulos = {
        "Par ou Ímpar",
        "Maior de dois números",
        "Média do aluno",
        "Exercício 4",
        "Exercício 5",
        "Exercício 6",
        "Exercício 7",
        "Exercício 8",
        "Exercício 9",
        "Exercício 10",
        "Exercício 11",
        "Exercício 12",
        "Exercício 13",
        "Exercício 14",
        "Exercício 15",
        "Exercício 16",
        "Exercício 17",
        "Exercício 18",
        "Exercício 19",
        "Exercício 20"
    };

    int paginaA = 0;
    int itensPorPagina = 7;
    int totalE = titulos.length;
    int totalPaginas = (int) Math.ceil((double) totalE / itensPorPagina);

    String opcao;

    do {

        int inicio = paginaA * itensPorPagina;
        int fim = Math.min(inicio + itensPorPagina, totalE);

        System.out.println("\n----- MENU DE EXERCÍCIOS -----");

        for (int i = inicio; i < fim; i++) {
            System.out.println((i + 1) + " - " + titulos[i]);
        }

        if (paginaA > 0) System.out.println("A - Anterior");
        if (paginaA < totalPaginas - 1) System.out.println("P - Próxima");
        System.out.println("V - Voltar");

        System.out.print("Escolha: ");
        opcao = sc.next();

        switch (opcao) {

            case "A":
            case "a":
                if (paginaA > 0) paginaA--;
                break;

            case "P":
            case "p":
                if (paginaA < totalPaginas - 1) paginaA++;
                break;

            case "V":
            case "v":
                return;

            default:
                int num = Integer.parseInt(opcao);
                executarExercicio(num, sc);
        }

    } while (true);
}

public static void executarExercicio(int num, Scanner sc) {

    switch (num) {

        case 1:
            exercicio1(sc);
            break;

        case 2:
            exercicio2(sc);
            break;

        case 3:
            exercicio3(sc);
            break;
        case 4:
            exercicio4(sc);
            break;
             case 5:
            exercicio5(sc);
            break;
             case 6:
            exercicio6(sc);
            break;
             case 7:
            exercicio7(sc);
            break;
             case 8:
            exercicio8(sc);
            break;
             case 9:
            exercicio9(sc);
            break;
             case 10:
            exercicio10(sc);
            break;
             case 11:
            exercicio11(sc);
            break;
             case 12:
            exercicio12(sc);
            break;
             case 13:
            exercicio13(sc);
            break;
             case 14:
            exercicio14(sc);
            break;
             case 15:
            exercicio15(sc);
            break;
             case 16:
            exercicio16(sc);
            break;
             case 17:
            exercicio17(sc);
            break;
             case 18:
            exercicio18(sc);
            break;
             case 19:
            exercicio19(sc);
            break;
             case 20:
            exercicio20(sc);
            break;
    }
}

public static void exercicio1(Scanner sc) {

    System.out.print("Digite número inteiro: ");
    int num = sc.nextInt();

    String resultado = (num % 2 == 0) ? "Par" : "Ímpar";

    System.out.println("O número é: " + resultado);
}

public static void exercicio2(Scanner sc) {

    System.out.print("Digite o primeiro número: ");
    int a = sc.nextInt();

    System.out.print("Digite o segundo número: ");
    int b = sc.nextInt();

    if (a > b) {
        System.out.println("Maior: " + a);
    } else {
        System.out.println("Maior: " + b);
    }
}

public static void exercicio3(Scanner sc) {

    System.out.print("Digite a 1° nota: ");
    double n1 = sc.nextDouble();

    System.out.print("Digite a 2° nota: ");
    double n2 = sc.nextDouble();

    double media = (n1 + n2) / 2;

    if (media >= 7) {
        System.out.println("Aprovado!");
    } else {
        System.out.println("Reprovado!");
    }
}

 public static void exercicio4(Scanner sc){
      System.out.print("Digite a temperatura: ");
        double temp = sc.nextDouble();

        String resultado = (temp < 15) ? "Frio"
                          : (temp <= 25) ? "Agradável"
                          : "Quente";

        System.out.println(resultado);

    }

    public static void exercicio5(Scanner sc){
         System.out.print("Digite o primeiro número: ");
        double a = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double b = sc.nextDouble();

        System.out.print("Operador (+, -, *, /): ");
        char op = sc.next().charAt(0);

        switch (op) {

            case '+':
                System.out.println(a + b);
                break;

            case '-':
                System.out.println(a - b);
                break;

            case '*':
                System.out.println(a * b);
                break;

            case '/':
                if (b != 0) {
                    System.out.println(a / b);
                } else {
                    System.out.println("Erro: divisão por zero");
                }
                break;

            default:
                System.out.println("Operador inválido");
        }
    }

        public static void exercicio6(Scanner sc){
             System.out.print("Digite o ano: ");
        int ano = sc.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println("Ano bissexto");
        } else {
            System.out.println("Não é bissexto");
        }
    }

        public static void exercicio7(Scanner sc){
             double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {

            if (a == b && b == c) {
                System.out.println("Equilátero");
            } 
            else if (a == b || a == c || b == c) {
                System.out.println("Isósceles");
            } 
            else {
                System.out.println("Escaleno");
            }

        } else {
            System.out.println("Não forma triângulo");
        }
    }

        public static void exercicio8(Scanner sc){
             System.out.print("Peso: ");
        double peso = sc.nextDouble();

        System.out.print("Altura: ");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);

        String classificacao;

        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc < 25) {
            classificacao = "Peso normal";
        } else if (imc < 30) {
            classificacao = "Sobrepeso";
        } else {
            classificacao = "Obesidade";
        }

        String saudavel = (imc >= 18.5 && imc < 25)
                ? "Dentro da faixa saudável"
                : "Fora da faixa saudável";

        System.out.println("IMC: " + imc);
        System.out.println(classificacao);
        System.out.println(saudavel);
    }

        public static void exercicio9(Scanner sc){
            int dia = sc.nextInt();

        switch (dia) {
            case 1: System.out.println("Domingo"); break;
            case 2: System.out.println("Segunda"); break;
            case 3: System.out.println("Terça"); break;
            case 4: System.out.println("Quarta"); break;
            case 5: System.out.println("Quinta"); break;
            case 6: System.out.println("Sexta"); break;
            case 7: System.out.println("Sábado"); break;
            default: System.out.println("Dia inválido");
        }
    }

        public static void exercicio10(Scanner sc){
             System.out.print("Digite um número: ");
        int n = sc.nextInt();

        String resultado = (n > 0) ? "Número positivo"
                          : (n < 0) ? "Número negativo"
                          : "Zero";

        System.out.println(resultado);
    }

        public static void exercicio11(Scanner sc){
            System.out.print("Digite a idade: ");
        int idade = sc.nextInt();

        if (idade < 12) {
            System.out.println("Ingresso: R$10");
        } else if (idade <= 60) {
            System.out.println("Ingresso: R$20");
        } else {
            System.out.println("Ingresso: R$10 (meia)");
        }
    }

        public static void exercicio12(Scanner sc){
             System.out.print("Digite a nota: ");
        int nota = sc.nextInt();

        if (nota >= 9) {
            System.out.println("Conceito A");
        } else if (nota >= 7) {
            System.out.println("Conceito B");
        } else if (nota >= 5) {
            System.out.println("Conceito C");
        } else {
            System.out.println("Conceito D");
        }
    }

        public static void exercicio13(Scanner sc){
              System.out.print("Digite o mês (1-12): ");
        int mes = sc.nextInt();

        switch (mes) {

            case 12: case 1: case 2:
                System.out.println("Verão");
                break;

            case 3: case 4: case 5:
                System.out.println("Outono");
                break;

            case 6: case 7: case 8:
                System.out.println("Inverno");
                break;

            case 9: case 10: case 11:
                System.out.println("Primavera");
                break;

            default:
                System.out.println("Mês inválido");
        }
    }

        public static void exercicio14(Scanner sc){
            int num1, num2, num3;

        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = sc.nextInt();

        System.out.print("Digite o terceiro número: ");
        num3 = sc.nextInt();

        if (num1 == num2 && num2 == num3) {
            System.out.println("Todos os números são iguais");
        } 
        else if (num1 >= num2 && num1 >= num3) {
            System.out.println("Maior: " + num1);
        } 
        else if (num2 >= num1 && num2 >= num3) {
            System.out.println("Maior: " + num2);
        } 
        else {
            System.out.println("Maior: " + num3);
        }
    }

        public static void exercicio15(Scanner sc){
                 String usuarioCorreto = "admin";
        String senhaCorreta = "1234";

        System.out.print("Usuário: ");
        String usuario = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        String resultado =
                (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta))
                        ? "Acesso permitido, Seja bem-vindo!"
                        : "Acesso negado";

        System.out.println(resultado);
    }

        public static void exercicio16(Scanner sc){
              System.out.print("Digite um número: ");
        int n = sc.nextInt();

        if (n % 3 == 0 && n % 5 == 0) {
            System.out.println("Múltiplo de 3 e 5");
        } 
        else if (n % 3 == 0) {
            System.out.println("Múltiplo apenas de 3");
        } 
        else if (n % 5 == 0) {
            System.out.println("Múltiplo apenas de 5");
        } 
        else {
            System.out.println("Não é múltiplo de nenhum");
        }
    }

        public static void exercicio17(Scanner sc){
            System.out.print("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        double finalValor;

        if (valor > 500) {
            finalValor = valor * 0.8;
        } 
        else if (valor >= 200) {
            finalValor = valor * 0.9;
        } 
        else {
            finalValor = valor;
        }

        System.out.println("Valor final: R$ " + finalValor);
    }

        public static void exercicio18(Scanner sc){
             System.out.print("Digite um número de 1 a 10: ");
        int n = sc.nextInt();

        switch (n) {

            case 1: System.out.println("I"); break;
            case 2: System.out.println("II"); break;
            case 3: System.out.println("III"); break;
            case 4: System.out.println("IV"); break;
            case 5: System.out.println("V"); break;
            case 6: System.out.println("VI"); break;
            case 7: System.out.println("VII"); break;
            case 8: System.out.println("VIII"); break;
            case 9: System.out.println("IX"); break;
            case 10: System.out.println("X"); break;

            default:
                System.out.println("Número inválido");
        }
    }

        public static void exercicio19(Scanner sc){
             System.out.print("Velocidade do veículo: ");
        double velocidade = sc.nextDouble();

        System.out.print("Limite da via: ");
        double limite = sc.nextDouble();

        double excesso = velocidade - limite;
        double percentual = (excesso / limite) * 100;

        if (velocidade <= limite) {
            System.out.println("Sem multa");
        } 
        else if (percentual <= 20) {
            System.out.println("Multa leve");
        } 
        else if (percentual <= 50) {
            System.out.println("Multa grave");
        } 
        else {
            System.out.println("Multa gravíssima + suspensão");
        }
    }

        public static void exercicio20(Scanner sc){
            System.out.print("Jogador 1 escolha (1-pedra, 2-papel, 3-tesoura): ");
        int j1 = sc.nextInt();

        System.out.print("Jogador 2 escolha (1-pedra, 2-papel, 3-tesoura): ");
        int j2 = sc.nextInt();

        int resultado;

        if (j1 == j2) {
            resultado = 0;
        } 
        else if ((j1 == 1 && j2 == 3) ||
                 (j1 == 2 && j2 == 1) ||
                 (j1 == 3 && j2 == 2)) {
            resultado = 1;
        } 
        else {
            resultado = 2;
        }

        String mensagem = (resultado == 0) ? "Empate"
             : (resultado == 1) ? "Jogador 1 venceu"
                : "Jogador 2 venceu";

        System.out.println(mensagem);
    }

public static void sistemaTeatro(Scanner sc) {

    char[][][] salas = new char[3][12][12];

    String[] nomes = {
        "Sala Beethoven",
        "Sala Mozart",
        "Sala Principal"
    };

    String[] espetaculos = {
        "O Fantasma da Ópera",
        "Hamlet",
        "Romeu e Julieta"
    };

    double[] precos = {50.0, 40.0, 60.0};

    for (int s = 0; s < 3; s++) {
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                salas[s][i][j] = 'L';
            }
        }
    }

    System.out.println("\nEscolha a sala:");
    for (int i = 0; i < nomes.length; i++) {
        System.out.println((i + 1) + " - " + nomes[i]);
    }

    int s = sc.nextInt() - 1;

    int opcao;

    do {
        System.out.println("1 - Mostrar sala");
        System.out.println("2 - Reservar");
        System.out.println("3 - Comprar");
        System.out.println("4 - Cancelar");
        System.out.println("5 - Relatório financeiro");
        System.out.println("0 - Voltar");

        opcao = sc.nextInt();

        switch (opcao) {

            case 1:
                mostrarSala(salas[s], nomes[s], espetaculos[s], precos[s]); 
                break;

            case 2:
                reservar(salas[s], sc); 
                break;

            case 3:
                comprar(salas[s], sc, precos[s]); 
                break;

            case 4:
                cancelar(salas[s], sc); 
                break;
            case 5:
                relatorio(salas[s], precos[s]); 
                break;
        }

    } while (opcao != 0);
}

public static void mostrarSala(char[][] sala, String nome, String esp, double preco) {

    System.out.println("\n---------------------------");
    System.out.println("SALA: " + nome);
    System.out.println("ESPETÁCULO: " + esp);
    System.out.println("INTEIRA: R$ " + preco);
    System.out.println("MEIA: R$ " + (preco / 2));
    System.out.println("------------------------------");

    System.out.println("   1  2  3  4  5  6  7  8  9 10 11 12");

    for (int i = 0; i < 12; i++) {

        System.out.print((char) ('A' + i) + " ");

        for (int j = 0; j < 12; j++) {

            char c = sala[i][j];

            String simbolo = (c == 'L') ? "[ ]" :
                             (c == 'R') ? "[R]" : "[X]";

            System.out.print(simbolo + " ");
        }

        System.out.println();
    }
}

public static void reservar(char[][] sala, Scanner sc) {

    System.out.print("Linha (A-L): ");
    char linhaChar = sc.next().toUpperCase().charAt(0);

    System.out.print("Coluna (1-12): ");
    int coluna = sc.nextInt();

    int linha = linhaChar - 'A';
    coluna--;

    if (sala[linha][coluna] == 'L') {
        sala[linha][coluna] = 'R';
        System.out.println("Reservado!");
    } else {
        System.out.println("Indisponível!");
    }
}

public static void comprar(char[][] sala, Scanner sc, double preco) {

    System.out.print("Linha (A-L): ");
    char linhaChar = sc.next().toUpperCase().charAt(0);

    System.out.print("Coluna (1-12): ");
    int coluna = sc.nextInt();

    int linha = linhaChar - 'A';
    coluna--;

    if (sala[linha][coluna] == 'X') {
        System.out.println("Já ocupado!");
        return;
    }

    if (sala[linha][coluna] == 'L') {
        System.out.println("Pagamento: R$ " + preco);
    } else {
        System.out.println("Pagamento restante: R$ " + (preco / 2));
    }

    sala[linha][coluna] = 'X';
}

public static void cancelar(char[][] sala, Scanner sc) {

    System.out.print("Linha (A-L): ");
    char linhaChar = sc.next().toUpperCase().charAt(0);

    System.out.print("Coluna (1-12): ");
    int coluna = sc.nextInt();

    int linha = linhaChar - 'A';
    coluna--;

    if (sala[linha][coluna] == 'R') {
        sala[linha][coluna] = 'L';
        System.out.println("Cancelado!");
    } else {
        System.out.println("Não é reserva!");
    }
}
  

// relatorio
public static void relatorio(char[][] sala, double preco) {

    int livres = 0;
    int reservadas = 0;
    int ocupadas = 0;

    for (int i = 0; i < 12; i++) {
        for (int j = 0; j < 12; j++) {

            if (sala[i][j] == 'L') livres++;
            else if (sala[i][j] == 'R') reservadas++;
            else if (sala[i][j] == 'X') ocupadas++;
        }
    }

    double totalArrecadado = ocupadas * preco;
    double totalReservas = reservadas * (preco / 2);
    double receitaPotencial = totalArrecadado + totalReservas;
    double receitaMaxima = (livres + reservadas + ocupadas) * preco;

    System.out.println("Livres: " + livres);
    System.out.println("Reservadas: " + reservadas);
    System.out.println("Ocupadas: " + ocupadas);

    System.out.println("Arrecadado: R$ " + totalArrecadado);
    System.out.println("Em reservas: R$ " + totalReservas);
    System.out.println("Potencial (reservas): R$ " + receitaPotencial);
    System.out.println("Máximo possível: R$ " + receitaMaxima);
}
}