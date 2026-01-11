package tr.edu.istiklal;

public class Person  {

    private String ad;
    private String adres;
    private String telno;
    private String mail;

    public Person(String ad,String adres,String telno,String mail){
        this.ad=ad;
        this.adres=adres;
        this.telno=telno;
        this.mail=mail;
    }
    public String getAd(){
        return this.ad;
    }
    @Override
    public String toString(){
        return "kisi"+this.ad;
    }








}
