package jogodavelha;

import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {

    	 Scanner sc = new Scanner(System.in);
         String[][] jogodavelha = new String[3][3];

         boolean ganhou = false;
         int jogadas = 0;
         String jogadorAtual = "[X]"; 

         
         for (int linha = 0; linha < 3; linha++) {
             for (int coluna = 0; coluna < 3; coluna++) {
                 jogodavelha[linha][coluna] = "[ ]";
             }
         }

         while (!ganhou && jogadas < 9) {
             
             System.out.println();
             for (int linha = 0; linha < 3; linha++) {
                 for (int coluna = 0; coluna < 3; coluna++) {
                     System.out.print(jogodavelha[linha][coluna]);
                 }
                 System.out.println();
             }

             System.out.println("\nVez do jogador " + jogadorAtual);

             
             int linhaEsc = 0;
             int colunaEsc = 0;
             boolean entradaValida = false;

             while (!entradaValida) {
                 System.out.print("Digite a linha (1-3): ");
                 linhaEsc = sc.nextInt() - 1;

                 System.out.print("Digite a coluna (1-3): ");
                 colunaEsc = sc.nextInt() - 1;

                 
                 if (linhaEsc >= 0 && linhaEsc <= 2 && colunaEsc >= 0 && colunaEsc <= 2) {
                     if (jogodavelha[linhaEsc][colunaEsc].equals("[ ]")) {
                         entradaValida = true;
                     } else {
                         System.out.println("Erro: Essa posição já está ocupada! Tente novamente.\n");
                     }
                 } else {
                     System.out.println("Erro: Digite apenas números de 1 a 3!\n");
                 }
             }

             
             jogodavelha[linhaEsc][colunaEsc] = jogadorAtual;
             jogadas++;

           
             if (
                 (jogodavelha[0][0].equals(jogadorAtual) && jogodavelha[0][1].equals(jogadorAtual) && jogodavelha[0][2].equals(jogadorAtual)) ||
                 (jogodavelha[1][0].equals(jogadorAtual) && jogodavelha[1][1].equals(jogadorAtual) && jogodavelha[1][2].equals(jogadorAtual)) ||
                 (jogodavelha[2][0].equals(jogadorAtual) && jogodavelha[2][1].equals(jogadorAtual) && jogodavelha[2][2].equals(jogadorAtual)) ||
                 (jogodavelha[0][0].equals(jogadorAtual) && jogodavelha[1][0].equals(jogadorAtual) && jogodavelha[2][0].equals(jogadorAtual)) ||
                 (jogodavelha[0][1].equals(jogadorAtual) && jogodavelha[1][1].equals(jogadorAtual) && jogodavelha[2][1].equals(jogadorAtual)) ||
                 (jogodavelha[0][2].equals(jogadorAtual) && jogodavelha[1][2].equals(jogadorAtual) && jogodavelha[2][2].equals(jogadorAtual)) ||
                 (jogodavelha[0][0].equals(jogadorAtual) && jogodavelha[1][1].equals(jogadorAtual) && jogodavelha[2][2].equals(jogadorAtual)) ||
                 (jogodavelha[0][2].equals(jogadorAtual) && jogodavelha[1][1].equals(jogadorAtual) && jogodavelha[2][0].equals(jogadorAtual))
             ) {
                 ganhou = true;
                 System.out.println("\n** O Jogador " + jogadorAtual + " VENCEU! **");
             }
             
             if (!ganhou) {
                 if (jogadorAtual.equals("[X]")) {
                     jogadorAtual = "[O]";
                 } else {
                     jogadorAtual = "[X]";
                 }
             }
         }

         
         if (!ganhou && jogadas == 9) {
             System.out.println("\n** DEU VELHA! Ninguém ganhou. **");
         }

         System.out.println("\nTabuleiro Final:");
         for (int linha = 0; linha < 3; linha++) {
             for (int coluna = 0; coluna < 3; coluna++) {
                 System.out.print(jogodavelha[linha][coluna]);
             }
             System.out.println();
         }

         
    
 
        
        sc.close();
    }
}