package model;

import java.sql.Date;

public class FullTimeStudent extends Student {

    public FullTimeStudent(int id, String firstName, String lastName, Date doj) {
        super(id, firstName, lastName, doj);
    }

    @Override
    public String getType() {
        return "Full-Time";
    }
}
