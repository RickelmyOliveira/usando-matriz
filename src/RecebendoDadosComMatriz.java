import java.util.Scanner;

public class RecebendoDadosComMatriz {
    public static void main(String[] args){
        int[][] matriz = new int[3][3];
        Scanner scanner = new Scanner(System.in);

        System.out.println("Matriz 3 x 3");
        for (int i = 0; i < matriz.length; i++){
            for(int j = 0; j < matriz[i].length; j++){
                System.out.print("Digite um número para ocupar a posição ["+i+"]["+j+"] da matriz: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println();
        System.out.println("Matriz resultante dos dados digitados pelo usuario.");
        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++){
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
