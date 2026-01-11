package tr.edu.istiklal;

import java.util.Date;

public class Loan {
    private double bakiye;
    private double faiz;
    private Date hesapTarih;

    public Loan(double bakiye, double faiz, Date hesapTarih) {
        this.bakiye = bakiye;
        this.faiz = faiz;
        this.hesapTarih = new Date();
    }

    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }

    public double getFaiz() {
        return faiz;
    }


    public double getFaizHesapla(double miktar) {
        return miktar * (faiz / 100);
    }


    public void getParacek(double miktar) {
        if (miktar > bakiye) {
            System.out.println("Çekmek istediğiniz tutar bakiyenizi geçmektedir");
        } else {
            setBakiye(bakiye - miktar);
            System.out.println(miktar + " TL çekildi. Kalan bakiye: " + bakiye);
        }
    }

    @Override
    public String toString() {
        return "Hesap Bilgileri : bakiye: " + bakiye +
                " TL, faiz oranı: " + faiz +
                "hesap tarihi: " + hesapTarih;
    }
}
