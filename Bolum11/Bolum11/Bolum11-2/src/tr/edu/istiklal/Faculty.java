package tr.edu.istiklal;

public class Faculty extends Person {

    private double ofissaat;
    private String rutbe;


    public Faculty(String ad,String adres,String telno,String mail,double ofissaat,String rutbe){
        super(ad,adres,telno,mail);
        this.ofissaat=ofissaat;
        this.rutbe=rutbe;
    }

    @Override
    public String toString(){
        return "Faculty"+getAd();
    }

}
