package model;

import java.sql.Date;

public class Student extends Person {

    protected int id;
    protected Date doj;

    public Student(int id, String firstName, String lastName, Date doj) {
        super(firstName, lastName);
        this.id = id;
        this.doj = doj;
    }

    public int getId() {
        return id;
    }

    public Date getDoj() {
        return doj;
    }

    @Override
    public String getType() {
        return "Student";
    }
}
