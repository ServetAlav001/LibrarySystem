import java.util.HashMap;

public class Uyeler {
    private String Isim;
    private int ID;


    public Uyeler(String isim,int id) {
        Isim = isim;
        ID = id;
    }

    public String getIsim() {
        return Isim;
    }

    public void setIsim(String isim) {
        Isim = isim;
    }



    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    @Override
    public String toString() {
        return "Uyeler{" +
                "Isim='" + Isim + '\'' +
                ", ID=" + ID +
                '}';
    }
}
