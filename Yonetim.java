import java.util.*;

public class Yonetim {
    private Set<Book> books = new HashSet<>();
    private Map<Integer,String> UyelerListesi = new HashMap<>();
    private Map<Integer,String> OduncKitaplar = new HashMap<>();


    //kitap ekle
    public void kitap_ekle(Book book){
        if(books.contains(book)){
            System.out.println("bu kitap (ISBN ) bilgisi zaten mevcut. kayit edilemez...");
        }else {
            books.add(book);
            System.out.println("kayit basarili bir sekilde gerceklestirildi...");
        }
    }
    //kitap sil
    public void kitap_Sil(Book book){
        if(books.contains(book)){
            books.remove(book);
            System.out.println("kitap silindi");
        }else {
            System.out.println("boyle bir kitap listede yok...");
        }
    }
    //kitap ara
    public boolean kitap_Ara(Book book){
        if(books.contains(book)){
            System.out.println("kitap mevcuttur..");
            return true;

        }else {
            System.out.println("boyle bir kitap listede yok...");
            return false;

        }
    }
    //kitap odünc al
    public void odunc_kitapAL(Book book){
        if(books.contains(book.getISBN()) && books.equals(book.getName())){
            books.remove(book);
            OduncKitaplar.put(book.getISBN(),book.getName());
            System.out.println("odun islemi basariyla gerceklestirilmistir. " +
                    "Lutfen iade suresi icerisinde iade ediniz...");
        }else if (!books.contains(book.getISBN()) || !books.equals(book.getName())){
            System.out.println("bu kitap bulunmamaktadir...");
        }

    }
    //kitap iade et
    public void kitap_iadeET(Book book){
        if (OduncKitaplar.isEmpty()){
            System.out.println("odunc kitap listesi bos...");
        } else if (books.contains(book.getISBN()) && books.equals(book.getName())) {
            OduncKitaplar.remove(book.getISBN(),book.getName());
            books.add(book);
            System.out.println("iadeniz icin tesekkur ederiz...");
        }else if(!books.contains(book.getISBN()) || !books.equals(book.getName())){
            System.out.println("bu kitap mevcut degildir...");
        }
    }
    //kitapları listele
    public void kitap_listesi(){
        if(books.isEmpty()){
            System.out.println("bu liste bos..");
        } else {
            System.out.println("kitaplar listeleniyor...");
            for (Book book:books) {
                System.out.println(book);
            }
        }
    }
    //odunc kitapları listele
    public void Odunckitap_listesi(){
        if(OduncKitaplar.isEmpty()){
            System.out.println("bu liste bos..");
        } else {
            System.out.println("kitaplar listeleniyor...");
                OduncKitaplar.toString();
        }
    }
    //uye kayit et
    public void uye_ekle(Uyeler uye){
        if(UyelerListesi.containsKey(uye.getID())){
            System.out.println("bu kayit (ID) mevcut...");
        }else{
            UyelerListesi.put(uye.getID(),uye.getIsim());
            System.out.println("uye kaydi gerceklestirildi...");
        }
    }
    //uye girişi
    public boolean uye_Girisi(Uyeler uye){
        if(UyelerListesi.containsKey(uye.getID()) && UyelerListesi.containsValue(uye.getIsim())){
            System.out.println("giris basarili...");
            return true;
        }else{
            System.out.println("boyle bir uye kaydi yok...");
            return false;
        }
    }
    //uye sil
    public void UyeKayit_Sil(Uyeler uye){
        if (UyelerListesi.isEmpty()){
            System.out.println("Uye kayit listesi bos...");
        }else if(UyelerListesi.containsKey(uye.getID()) && UyelerListesi.containsValue(uye.getIsim())){
            UyelerListesi.remove(uye.getID(),uye.getIsim());
            System.out.println("kayit silme islemi basarili bir sekilde gerceklestirildi...");
        }
    }
    //uyeleri listele
    public void Uye_Listesi(){
        if(UyelerListesi.isEmpty()){
            System.out.println("hicbir kayit bulunamadi...");
        }else{
            System.out.println("uyeler listeleniyor...");

            System.out.println(UyelerListesi.toString());
        }
    }

}
