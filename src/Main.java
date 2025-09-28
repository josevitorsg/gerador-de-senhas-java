import jdk.jshell.spi.SPIResolutionException;

import java.security.SecureRandom;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        OpcoesUsuario escolhas = new OpcoesUsuario();

        escolhas.escolherTamanho();
        escolhas.escolherEspeciais();
        escolhas.escolherMaiuscula();
        escolhas.escolherNumeros();



        System.out.println("GERADOR DE SENHAS");

        String maiusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String minusculas = "abcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String especiais = "!@#$%^&*()-_=+[]{};:,.<>/?~";


        StringBuilder caracteresPermitidos = new StringBuilder(minusculas);

        if(escolhas.incluirMaiuscula){
            caracteresPermitidos.append(maiusculas);
        }
        if(escolhas.incluirEspeciais){
            caracteresPermitidos.append(especiais);
        }
        if (escolhas.incluirNumeros){
            caracteresPermitidos.append(numeros);
        }



        StringBuilder senhaGerada = new StringBuilder();
        SecureRandom random = new SecureRandom();

        for (int i = 0; i < escolhas.tamanhoSenha; i++){
            int index = random.nextInt(caracteresPermitidos.length());
            senhaGerada.append(caracteresPermitidos.charAt(index));

        }

        System.out.println("=====================");

        System.out.println("SENHA GERADA: " + senhaGerada);

        System.out.println("=====================");


    }
}
