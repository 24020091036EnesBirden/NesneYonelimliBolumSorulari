package test;
import tr.edu.istiklal.*;
public class TestProgram {

    public static void main(String[] args) {

        Person person = new Person(
                "Ali Yılmaz",
                "Ankara, Türkiye",
                "555-1234",
                "ali.yilmaz@example.com"
        );

        Student student ;
        student = new Student(
                "Ayşe Demir",
                "İstanbul, Türkiye",
                "555-5678",
                "ayse.demir@edu.com",
                 "1"
        );


        MyDate hiredDate = new MyDate(2025, 11, 07);


        Employee employee = new Employee(
                "Mehmet Kaya",
                "İzmir, Türkiye",
                "555-9012",
                "mehmet.kaya@company.com",
                "Ofis A101",
                75000.00,
                hiredDate
        );

        Faculty faculty;
        faculty = new Faculty(
                "Sait çelik",
                "Reyhanlı Hatay",
                "5510785823",
                "24020091023@istiklal.edu.tr",
                11111,
                "junior"
        );


        Staff staff = new Staff(
                "Enes birden",
                "Urfa, Türkiye",
                "555-7890",
                "enesbirden",
                "Dr."
        );


        System.out.println("----------------------------------------");
        System.out.println(person.toString());
        System.out.println(student.toString());
        System.out.println(employee.toString());
        System.out.println(faculty.toString());
        System.out.println(staff.toString());
        System.out.println("enes birdenin unvanı :    "+staff.getUnvan()+staff.getAd());
        System.out.println("----------------------------------------");
        System.out.println("Ayşe Demirin Sinifi: " + student.getSinifString());
        System.out.println("Mehmet Kaya'nın İşe Alım Tarihi: " + hiredDate.toString());
    }
}