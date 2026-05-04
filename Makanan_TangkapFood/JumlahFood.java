package Makanan_TangkapFood;

import Makanan_KerangMove.*;
import Makanan_FoodBear.*;

/**
 * Nama : AL FAYYADH BIN BOMIEDIN
 * Tarikh : 27 Apr 2026
 * Masa : 9:30:58 am
 */
public class JumlahFood {
    double nasiAyam = 6, nasiTomato = 6.5, nasiAyamPenyet = 7, caj = 8.5, jumlah;
    public void JumlahFood(int nasi1, int nasi2, int nasi3){
        
        Makanan_FoodBear.NasiAyamFood nasiAyam = new Makanan_FoodBear.NasiAyamFood();
        Makanan_FoodBear.NasiAyamPenyetFood nasiPenyet = new Makanan_FoodBear.NasiAyamPenyetFood();
        Makanan_FoodBear.NasiTomatoFood nasiTomato = new Makanan_FoodBear.NasiTomatoFood();
        
        jumlah = ((nasiAyam.kira(nasi1))+(nasiPenyet.kira(nasi3))+(nasiTomato.kira(nasi2))+caj);
        System.out.println("Caj Penghantaran: RM"+caj);
        System.out.println("JUMLAH: RM"+jumlah);
    }
    public void paparTangkapFood(int nasi1, int nasi2, int nasi3){
        System.out.println("Nasi Ayam RM"+nasiAyam+" x "+nasi1+" : RM"+(nasiAyam*nasi1));
        System.out.println("Nasi Tomato RM"+nasiTomato+" x "+nasi2+" : RM"+(nasiTomato*nasi2));
        System.out.println("Nasi Ayam Penyet RM"+nasiAyamPenyet+" x "+nasi3+" : RM"+(nasiAyamPenyet*nasi3));
        JumlahFood(nasi1, nasi2, nasi3);
    }
}
