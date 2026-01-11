package tr.edu.istiklal;

public class Student extends Person{

    private static final String BIRINCISINIF = "1";
    private static final String IKINCISINIF="2";
    private static final String UCUNCUSINIF="3";
    private static final String SONSINIF="4";

    private String sinif;


    public Student(String ad, String adres, String telno, String mail, String sinif ){
        super(ad, adres, telno, mail);
        this.sinif=sinif;
    }

    public String getSinifString(){
        return switch (sinif){
            case BIRINCISINIF -> "birincisinif";
            case IKINCISINIF -> "ikincisinif";
            case UCUNCUSINIF -> "ucuncusinif";
            case SONSINIF -> "sonsinif";
            default -> "yanlıs";
        };
    }



    @Override
    public String toString(){
        return "student"+getAd();
    }





}
