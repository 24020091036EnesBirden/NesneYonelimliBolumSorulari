package tr.edu.istiklal;

import java.util.ArrayList;

public class Course {

    private String coursName;
    private ArrayList<String>ogrenci=new ArrayList<>();
    private int numberOfStudents;

    public Course(String coursName){
        this.coursName=coursName;
    }
    public void addStudent(String student){
            ogrenci.add(student);
            numberOfStudents++;
    }

    public ArrayList<String> getOgrenci() {
        return ogrenci;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }
    public String getCoursName(){
        return coursName;
    }

}
