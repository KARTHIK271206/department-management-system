package college.model;

public class Department {
    private String code, name, hod;       // private: only this class
    private int faculty, students;
    protected String block;               // protected: package + subclasses
    int established;                      // default: same package only

    public Department(String code, String name, String hod,
                      int faculty, int students, String block, int established) {
        this.code = code; this.name = name; this.hod = hod;
        this.faculty = faculty; this.students = students;
        this.block = block; this.established = established;
    }
    public String getCode() { return code; }
    public String getName() { return name; }
    public void display() {
        System.out.println("-----------------------------------");
        System.out.println("Department : " + code + " - " + name);
        System.out.println("HOD        : " + hod);
        System.out.println("Faculty    : " + faculty);
        System.out.println("Students   : " + students);
        System.out.println("Block      : " + block);
        System.out.println("Established: " + established);
    }
}
