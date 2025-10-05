import java.util.Scanner;

public class Main{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        Yonetim yonetim = new Yonetim();
        String islemler = "islemler:\n" +
                "1.islem=kitap ekle\n" +
                "2.islem=kitap sil\n" +
                "3.islem=kitap ara\n" +
                "4.islem=kitap listele\n" +
                "5.islem=uye girisi\n" +
                "6.islem=Kayıt Ol\n" +
                "7.islem=uyeleri listele\n" +
                "8.islem=islemler\n" +
                "q.islem=cikis yap\n";

        System.out.println("kutuphaneye hosgeldiniz...");
        System.out.println("*********************");
        System.out.println(islemler);
        System.out.println("*********************");
        System.out.println("yukardaki islemlerden birini seciniz...");

        while (true){
            System.out.println("bir islem secin: ");
            String islem = scanner.next();

            if(islem.equals("1")){
                System.out.println("kitap ismini giriniz: ");
                String isim = scanner.next();
                System.out.println("kitap ISBN giriniz:");
                int ISBN = scanner.nextInt();
                Book book = new Book(isim,ISBN);
                yonetim.kitap_ekle(book);
            }
            else if(islem.equals("2")){
                System.out.print("kitap ismini giriniz: ");
                String isim = scanner.next();
                System.out.print("kitap ISBN giriniz:");
                int ISBN = scanner.nextInt();
                Book book = new Book(isim,ISBN);
                yonetim.kitap_Sil(book);
            }
            else if(islem.equals("3")){
                System.out.print("kitap ismi giriniz: ");
                String isim = scanner.next();
                System.out.print("kitap ISBN bilgisi giriniz: ");
                int ISBN = scanner.nextInt();
                Book book = new Book(isim,ISBN);
                yonetim.kitap_Ara(book);
            }
            else if(islem.equals("4")){
                yonetim.kitap_listesi();
            }
            else if(islem.equals("5")){
                System.out.print("uye ismi giriniz: ");
                String isim = scanner.next();
                System.out.print("ID bilgisi giriniz: ");
                int ID = scanner.nextInt();
                Uyeler uye = new Uyeler(isim,ID);
                yonetim.uye_Girisi(uye);
            }
            else if(islem.equals("6")){
                System.out.print("uye ismi giriniz: ");
                String isim = scanner.next();
                System.out.print("ID bilgisi giriniz: ");
                int ID = scanner.nextInt();
                Uyeler uye = new Uyeler(isim,ID);
                yonetim.uye_ekle(uye);
            }
            else if(islem.equals("7")){
                yonetim.Uye_Listesi();
            }
            else if(islem.equals("8")){
                System.out.println(islemler);
            }
            else if(islem.equals("q")){
                System.out.println("sistemden cikiliyor...");
                break;
            }
            else {
                System.out.println("yanlis bir islem sectiniz...");
            }

        }


    }

}