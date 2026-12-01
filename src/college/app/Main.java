package college.app;

import college.model.Department;
import college.service.DepartmentService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DepartmentService svc = new DepartmentService();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\n1.All departments  2.Search by code  3.Exit : ");
            int ch = sc.nextInt();
            if (ch == 1) svc.showAll();
            else if (ch == 2) {
                System.out.print("Code (CSE/ISE/ECE/MECH): ");
                Department d = svc.find(sc.next());
                if (d != null) d.display(); else System.out.println("Not found.");
            } else break;
        }
    }
}
