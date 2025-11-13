import java.util.Scanner;
public class importMatriks
 {
    public static void main(String[] args) {

        Scanner input = new Scanner (System.in);
        int matriksA[][] = new int [2][2];
        int matriksB[][] = new int [2][2];
        int hasil[][] = new int [2][2];

        System.out.println("Masukkan elemen matriksA: ");
        for (int i = 0; i< 2; i++){
            for (int j = 0; j< 2; j++){
                matriksA[i][j]=input.nextInt();
            }
        }

        System.out.println("Masukkan elemen matriksB: ");
        for (int i = 0; i< 2; i++){
            for (int j = 0; j< 2; j++){
                matriksB[i][j]=input.nextInt();
            }
        }

        System.out.println("Hasil penjumlahan matriksA dan matriksB: ");
        for (int i = 0; i< 2; i++){
            for (int j = 0; j< 2; j++){
                hasil[i][j]=matriksA [i][j]+matriksB [i][j];
                System.out.println(hasil[i][j] + " "); 
            }
        }
        
    }
    
}
