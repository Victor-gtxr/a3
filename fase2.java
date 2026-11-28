import java.util.Scanner;

//CORES
final String branco = "\u001B[0m";
final String verm = "\u001B[31m";
final String verd = "\u001B[32m";
final String azul = "\u001B[34m";

void main() {

    System.out.println("CONFERENCIA FASES");
    System.out.println("1. CONFERENCIA");

    Scanner dados = new Scanner(System.in);


    // VARIAVEIS
    String resposta = "";
    boolean concluido = false;
    System.out.println("\n O System.out.println é um método que permite exibir mensagens ao usuário.");

    System.out.println("------------------------------------------");

    System.out.println("\n"+
            "\t import java.util.Scanner;\n" +
            "\n" +
            "\n" +
            "\t public class Main {\n" +
            "   \t public static void main(String[] args) {\n" +
            "       \n\t Scanner dados = new Scanner(System.in);\n" +
            "       \t System."  + verd + "out" + branco + ".println(\"\\t -- REGISTRO INICIO HISTORIA--\");\n" +
            "\n\t System." + verd + "out" + branco + ".println(\" " + azul + "TEXTO" + branco +       " \")" + "\n");

    System.out.println("------------------------------------------");

    System.out.println(" Este é um exemplo de como a máquina mostra informações no terminal ");
    System.out.println("Dica: Para ver o funcionamento, digite o comando com um " + azul + "TEXTO" + branco + " da sua escolha");
    while (concluido == false) {

        System.out.print("DIGITE: ");
        resposta = dados.nextLine();
        if (resposta.contains("System.out.println(\"") && resposta.contains("\");")){
            resposta = resposta.replace("System.out.println(\"" , "");
            resposta = resposta.replace("\");" , "");
            concluido = true;
            System.out.println( verd + "Codigo correto !!" + branco);

        }else{
            System.out.println( verm +  "Codigo Incorreto" + branco );
        }
      ClearConsole.limpar();
        //rodar proxima fase pos custcine
    }
    System.out.println("--------------SAIDA------------");
    System.out.println(resposta);

}