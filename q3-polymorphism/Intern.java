
// Student: Frank Atsu Zuh
// Student ID: 22481847
// Question 3: Polymorphism

public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
