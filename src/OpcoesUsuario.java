import java.sql.SQLOutput;
import java.util.Scanner;

public class OpcoesUsuario {

    int tamanhoSenha;
    boolean incluirMaiuscula;
    boolean incluirNumeros;
    boolean incluirEspeciais;

    public Scanner configuracoes = new Scanner(System.in);

    public void escolherTamanho(){
        System.out.println("Qual tamanho da senha?(minimo 8)");
        tamanhoSenha = configuracoes.nextInt();
        configuracoes.nextLine(); // limpa buffer do scanner
        if(tamanhoSenha < 8){
            System.out.println("*Escolha um tamanho de pelo menos 8 digitos*");
        }
    }

    void escolherMaiuscula(){
        System.out.println("Incluir letras maiusculas? (S/N) ");
        String resposta = configuracoes.nextLine();
        incluirMaiuscula = resposta.equalsIgnoreCase("s");
    }

    void escolherNumeros(){
        System.out.println("Incluir números? (S/N)");
        String resposta = configuracoes.nextLine();
        incluirMaiuscula = resposta.equalsIgnoreCase("s");
    }

    void escolherEspeciais(){
        System.out.println("Incluir especiais? (S/N)");
        String resposta = configuracoes.nextLine();
        incluirEspeciais = resposta.equalsIgnoreCase("s");
    }

}