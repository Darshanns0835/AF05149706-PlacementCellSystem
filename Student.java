package placement;


public class Student {
    int id;
    String name, email, branch, company;
    double cgpa;
    boolean placed;

    public Student() {}

    public Student(String name, String email, String branch,
                   double cgpa, boolean placed, String company) {
        this.name    = name;
        this.email   = email;
        this.branch  = branch;
        this.cgpa    = cgpa;
        this.placed  = placed;
        this.company = company;
    }

    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Branch: " + branch
             + " | CGPA: " + cgpa + " | Placed: " + (placed ? "Yes" : "No")
             + " | Company: " + (company != null ? company : "N/A");
    }
}