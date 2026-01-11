package tr.edu.istiklal;

public class MyDate {

    private int yil;
    private int ay;
    private int gun;

    public MyDate(int yil,int ay,int gun){
            this.yil=yil;
            this.ay=ay;
            this.gun=gun;

    }
    @Override
    public String toString() {
        return String.format("%02d/%02d/%d", gun, ay, yil);
    }


}
