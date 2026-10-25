import java.util.Scanner;
void main() {

    System.out.println("CONFERENCIA FASES");
    System.out.println("1. CONFERENCIA");

    Scanner dados = new Scanner(System.in);

    String resposta = "";
    boolean concluido = false;
    System.out.println("\n" + "\n" + "\n"+
            "\t import java.util.Scanner;\n" +
            "\n" +
            "\n" +
            "\t public class Main {\n" +
            "   \t public static void main(String[] args) {\n" +
            "       \t Scanner dados = new Scanner(System.in);\n" +
            "       \t System.out.println(\"\\t -- REGISTRO INICIO HISTORIA--\");\n" +
            "\t System.out.println(''         '')" + "\n");

    //conferir entrada de texto string
    System.out.println(" Dica: Complete o System.out.println(''         '') dizendo ao sistema ''Iniciar'' . \nDIGITE :");
    while (concluido == false ) {

        resposta = dados.nextLine();
        System.out.println("System.out.println(''" + resposta + "'');");
        if (resposta.equalsIgnoreCase("iniciar")) {
            concluido = true;

        }
        //rodar proxima fase pos custcine
    }
}