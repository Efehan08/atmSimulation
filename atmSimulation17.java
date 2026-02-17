import java.util.Scanner;

class Banka {
    String hesapSahipAdi;
    double bakiye;
    int sifre ;
    boolean girisBasariliMi = false;

    void parayatir() {

        sifreKontrol();

        Scanner input = new Scanner(System.in);
        System.out.println("Yatırmak istediğiniz miktarı yazın");
        double yatirilan = input.nextDouble();

        bakiye += yatirilan;

        System.out.println("Hesabınıza "+yatirilan+" TL yatırıldı. Yeni bakiye: "+bakiye+" TL.");
    }

    void paraCekme() {

        sifreKontrol();

            while (true) {
                Scanner input = new Scanner(System.in);
                System.out.println("Çekmek istediğiniz tutarı giriniz: ");
                double cekilen = input.nextDouble();

                if (cekilen > bakiye) {
                    System.out.println("Bakiye Yetersiz. Bakiyeniz: " + bakiye + " TL. Lütfen Yeniden Deneyiniz");
                } else {
                    bakiye -= cekilen;
                    System.out.println("İşlem Başarılı .Yeni bakiye: " + bakiye + " TL.");
                    break;
                }
            }
    }

    boolean sifreKontrol() {
        if (girisBasariliMi == true) {
            return true;
        }
        int hak = 3;
        while (hak >= 0) {
            Scanner input = new Scanner(System.in);
            System.out.println("Şifrenizi Giriniz: ");
            int sifre1 = input.nextInt();

            if (sifre1 == sifre) {
                girisBasariliMi = true;
                return true;
            } else {
                hak--;
                System.out.println("Şifre Yanlış! Kalan Hakkınız: "+hak);
            }if (hak == 0) {
                System.out.println("----------------\nHesap Bloke Oldu.\n----------------");
                return false;
            }
        }
        return false;
    }
}
public class atmSimulation17 {
    public static void main(String[] args) {
        Banka bankaHesabi = new Banka();
        bankaHesabi.hesapSahipAdi = "Efehan";
        bankaHesabi.sifre = 1234;
        bankaHesabi.bakiye = 5000;

        bankaHesabi.parayatir();
        bankaHesabi.paraCekme();
    }
}