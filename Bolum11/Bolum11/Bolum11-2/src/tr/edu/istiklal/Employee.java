package tr.edu.istiklal;

public class Employee extends Person{

    private String ofis;
    private double maas;
    private MyDate isealim;
    public Employee(String name, String address, String phoneNumber, String emailAddress,
                    String office, double salary, MyDate dateHired) {
        super(name, address, phoneNumber, emailAddress);
        this.ofis = ofis;
        this.maas = maas;
        this.isealim=isealim;
    }


    @Override
    public String toString() {
        return "Employee: " + getAd();
    }















}
