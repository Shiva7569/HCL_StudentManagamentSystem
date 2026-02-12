package model;
import java.sql.Date;
public class PartTimeStudent extends Student {
    public PartTimeStudent(int id, String firstName, String lastName, Date doj) {
        super(id, firstName, lastName, doj);
    }
    @Override
    public String getType() {
        return "Part-Time";
    }
}
