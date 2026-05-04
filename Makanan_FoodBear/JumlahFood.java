package Makanan_FoodBear;
import Makanan_FoodBear.*;

/**
 * Nama : AL FAYYADH BIN BOMIEDIN
 * Tarikh : 27 Apr 2026
 * Masa : 9:30:58 am
 */
public class JumlahFood {
    //Instance object
    Makanan_FoodBear.NasiAyamFood nasiAyamObj = new Makanan_FoodBear.NasiAyamFood();
    Makanan_FoodBear.NasiAyamPenyetFood nasiPenyetObj = new Makanan_FoodBear.NasiAyamPenyetFood();
    Makanan_FoodBear.NasiTomatoFood nasiTomatoObj = new Makanan_FoodBear.NasiTomatoFood();
        
    //Instance variable
    double nasiAyam = nasiAyamObj.harga, 
           nasiTomato = nasiTomatoObj.harga, 
           nasiAyamPenyet = nasiPenyetObj.harga, 
           caj = 8.5, 
           jumlah;
        
    public void JumlahFood(int nasi1, int nasi2, int nasi3){ //Masukkan pada method  yang kita panggil
        jumlah = ((nasiAyamObj.kira(nasi1))+(nasiPenyetObj.kira(nasi3))+(nasiTomatoObj.kira(nasi2))+caj);
        System.out.println("Caj Penghantaran: RM"+caj);
        System.out.println("JUMLAH: RM"+jumlah);
    }
    public void paparFoodBear(int nasi1, int nasi2, int nasi3){ //Untuk mendapatkan kuantiti
        System.out.println("Nasi Ayam RM"+nasiAyam+" x "+nasi1+" : RM"+(nasiAyam*nasi1));
        System.out.println("Nasi Tomato RM"+nasiTomato+" x "+nasi2+" : RM"+(nasiTomato*nasi2));
        System.out.println("Nasi Ayam Penyet RM"+nasiAyamPenyet+" x "+nasi3+" : RM"+(nasiAyamPenyet*nasi3));
        JumlahFood(nasi1, nasi2, nasi3);
    }
}
