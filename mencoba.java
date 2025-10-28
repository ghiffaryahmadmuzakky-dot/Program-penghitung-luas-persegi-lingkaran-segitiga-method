import java.util.Scanner;

public class mencoba {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean kondisiapp = true;
        double sisi;
        while (kondisiapp){

            System.out.println("Menu: ");
            System.out.println("1. menghitung luas persegi");
            System.out.println("2. menghitung luas persegi panjang");
            System.out.println("3. menghitung luas lingkaran");
            System.out.println("4. menghitung luas segitiga");
            System.out.print("Pilihan anda: ");
            int menu = in.nextInt();
            switch (menu){
                case 1:
                    System.out.print("Masukkan panjang sisi persegi: ");
                    sisi = in.nextDouble();
                    persegi(sisi);
                    break;
                case 2:
                    System.out.print("Masukkan panjang persegi panjang: ");
                    sisi = in.nextDouble();
                    System.out.print("Masukkan lebar persegi panjang: ");
                    double sisi2 = in.nextDouble();
                    persegi(sisi, sisi2);
                    break;
                case 3:
                    segitiga();
                    break;
                case 4:
                    lingkaran();
                    break;
            }
            System.out.println("\nApakah anda ingin mengulang program?\n 1. Ya      2. Tidak");
            int ulang = in.nextInt();
            if (ulang == 2){
                kondisiapp = false;
            }
        }
    }

    static void persegi(double sisi){
        double luas=sisi * sisi;
        System.out.printf("Luas Persegi: %.2f", luas);
    }
    static void persegi(double sisi, double sisi2){
        double luas=sisi*sisi2;
        System.out.printf("Luas Persegi Panjang: %.2f", luas);
    }
    static void segitiga(){
        double a, b, luas;
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan a: ");
        a = input.nextDouble();
        System.out.print("Masukkan b: ");
        b = input.nextDouble();

        luas=(a*b)/2;
        System.out.printf("Luas Segitiga: %.2f", luas);
    }
    static void lingkaran(){
        Scanner input = new Scanner(System.in);
        double luas, r;
        System.out.print("Masukkan r: ");
        r = input.nextDouble();
        if(r%7==0){
            luas=22d/7d*(r*r);
        }else{
            luas=3.14d*(r*r);
        }
        System.out.printf("Luas lingkaran: %.2f", luas);
    }
}
