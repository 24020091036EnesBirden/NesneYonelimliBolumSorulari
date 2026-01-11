package tr.edu.istiklal;

public class Staff extends Person{

    private String unvan;

    public Staff(String ad,String adres,String telno,String mail,String unvan){
        super(ad, adres, telno, mail);
        this.unvan=unvan;
    }
    public String getUnvan(){
        return this.unvan;
    }


    @Override
    public String toString(){
        return "Staff"+getAd();
    }





}
