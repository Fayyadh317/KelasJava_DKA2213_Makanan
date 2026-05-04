package Makanan_Main;

/**
 * Nama : AL FAYYADH BIN BOMIEDIN
 * Tarikh : 27 Apr 2026
 * Masa : 9:35:27 am
 */
import java.util.Scanner;
public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int kodMenu = 0;
        do{
            try{
                System.out.println("=== RESTORAN NUR KASIH ===\n");
                System.out.print("1. Bilangan Nasi Ayam: ");
                int nasi1 = input.nextInt();
                System.out.print("2. Bilangan Nasi Tomato: ");
                int nasi2 = input.nextInt();
                System.out.print("3. Bilangan Nasi Ayam Penyet: ");
                int nasi3 = input.nextInt();
                
                System.out.println("\n=== JUMLAH PESANAN MAKANAN BESERTA CAJ PENGHANTARAN ===");
                System.out.println("\n<<< FOOD BEAR >>>");
                Makanan_FoodBear.JumlahFood JumlahFoodBear = new Makanan_FoodBear.JumlahFood();
                JumlahFoodBear.paparFoodBear(nasi1, nasi2, nasi3);
                
                System.out.println("\n<<< KERANG FOOD >>>");
                Makanan_KerangMove.JumlahFood JumlahKerangMove = new Makanan_KerangMove.JumlahFood();
                JumlahKerangMove.paparKerangMove(nasi1, nasi2, nasi3);
                
                System.out.println("\n<<< TANGKAP FOOD >>>");
                Makanan_TangkapFood.JumlahFood JumlahTangkapFood = new Makanan_TangkapFood.JumlahFood();
                JumlahTangkapFood.paparTangkapFood(nasi1, nasi2, nasi3);
            }
            catch(Exception e){
                System.out.println("Salah input!");
                input.next();
                kodMenu = 0;
            }
        }
        while(kodMenu > 0 || kodMenu < 4);
    }
}
