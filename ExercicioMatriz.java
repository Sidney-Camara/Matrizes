public class ExercicioMatriz {
    public static void main(String[] args){
        int[][] matrizDoUsuario = new int[3][3];

        matrizDoUsuario[0][0] = 5;
        matrizDoUsuario[0][1] = 15;
        matrizDoUsuario[0][2] = 25;

        matrizDoUsuario[1][0] = 1;
        matrizDoUsuario[1][1] = 10;
        matrizDoUsuario[1][2] = 20;

        matrizDoUsuario[2][0] = 10;
        matrizDoUsuario[2][1] = 30;
        matrizDoUsuario[2][2] = 40;

        for (int i = 0; i < matrizDoUsuario.length; i++) {
            for (int j = 0; j < matrizDoUsuario[i].length; j++) {

                System.out.print(matrizDoUsuario[i][j] + " ");
            }
            System.out.println();
        }
    }
}
