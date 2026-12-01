package college.service;

import college.model.Department;
import java.util.ArrayList;

public class DepartmentService {
    private final ArrayList<Department> list = new ArrayList<>();

    public DepartmentService() {  // sample data
        add(new Department("CSE", "Computer Science & Engineering", "Dr. A. Rao", 42, 540, "Main Block", 1998));
        add(new Department("ISE", "Information Science & Engineering", "Dr. B. Nair", 36, 480, "Main Block", 2001));
        add(new Department("ECE", "Electronics & Communication", "Dr. C. Iyer", 40, 500, "Tech Block", 1996));
        add(new Department("MECH", "Mechanical Engineering", "Dr. D. Shetty", 34, 420, "Workshop Block", 1992));
    }
    public void add(Department d) { list.add(d); }
    public void showAll() { for (Department d : list) d.display(); }
    public Department find(String code) {
        for (Department d : list)
            if (d.getCode().equalsIgnoreCase(code)) return d;
        return null;
    }
}
