import java.util.Scanner;

public class LthSwitchB {
   public static void main(String[] args) {

    Scanner ns = new Scanner(System.in);

    System.out.println("======MENU=====");
    System.out.println("1.persegi");
    System.out.println("2.persegi panjang");
     System.out.println("3.EXIT");
     System.out.println("masukan pilihan anda=");
     int pilihan = ns.nextInt();


     switch (pilihan) {
        case 1:
             System.out.println("Luas persegi");
             int LuasP, sisi;
             System.out.println("Masukan sisii");
             sisi = ns.nextInt();

             LuasP = sisi * sisi;

             if (LuasP > 50) {
                System.out.println("besar");     
             }else if (LuasP > 25) {
                System.out.println("sedang");
             }else{
                System.out.println("kecil");
             }
             
            break;

            case 2:
            System.out.println("=======LUAS PERSEGI PANJANG=====");
             int LuasPP, panjang, lebar;
             System.out.println("Masukan panjangPP");
             panjang = ns.nextInt();
             System.out.println("masukan lebarPP");
             lebar = ns.nextInt();

             LuasPP = panjang * lebar;

             if (LuasPP > 0 && LuasPP < 200) {
                System.out.println("ERROR");     
             }else if (LuasPP > 50 && LuasPP <= 200) {
                System.out.println("BESAR");
             }else if (LuasPP > 25 && LuasPP < 51){
                System.out.println("SEDANG");
             }else{
                System.out.println("KECIL");
             }
             break;

            case 3:
               break;
         default:
            System.out.println("Pilihan invalid");
            break;
     }

    
}
}