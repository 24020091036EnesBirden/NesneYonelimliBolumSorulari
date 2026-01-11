package test;
import tr.edu.istiklal.Course;



public class TestCourse {
    public static void main(String[] args) {

       Course c1=new Course("ros2");
       c1.addStudent("sait");
       c1.addStudent("enes");
       System.out.println("ogrenci sayısı: "+c1.getNumberOfStudents());
       System.out.println("ogrenciler: "+c1.getOgrenci());

    }
}