public class EmployeeBook {
    private static Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public static void printAllEmployees() {
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    public static double getMidlSalary() {
        double sum = 0.0;
        int count = 0;
        for (Employee e : employees) {
            if (e != null) {
                sum += e.getSalary();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        } else {
            return sum / count;
        }
    }

    public static void printTax(String type) {
        for (Employee e : employees) {
            if (e == null) continue;
            int salary = e.getSalary();
            double tax = 0;
            switch (type) {
                case "PROPORTIONAL":
                    tax = salary * 0.13;
                    break;
                case "PROGRESSIVE":
                    if (salary <= 150) tax = salary * 0.13;
                    else if (salary <= 350) tax = salary * 0.17;
                    else tax = salary * 0.21;
                    break;
            }
            System.out.println(e.getFullName() + ": налог = " + tax);
        }
    }

    public static void indexDepartmentSalary(int department, int percent) {
        for (Employee e : employees) {
            if (e == null) continue;
            if (e.getDepartment() == department) {
                int oldSalary = e.getSalary();
                int newSalary = oldSalary + oldSalary * percent / 100;
                e.setSalary(newSalary);
            }
        }
    }

    public static void calculateSalaryMaxDep(int department, int maxSalary) {
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            if (e != null && e.getDepartment() == department && e.getSalary() > maxSalary) {
                System.out.print("№" + (i + 1) + ": ");
                e.printShortInfo();
                break;
            }
        }
    }

    public static void findEmployeesWithLowerSalary(int wage, int employeeNumber) {
        int found = 0;
        int i = 0;
        while (i < employees.length && found < employeeNumber) {
            Employee e = employees[i];
            if (e != null && e.getSalary() < wage) {
                e.printShortInfo();
                found++;
            }
            i++;
        }
    }

    public boolean containsEmployee(Employee emp) {
        for (Employee e : employees) {
            if (e != null && e.equals(emp)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e != null && e.getId() == id) {
                return e;
            }
        }
        return null;
    }
}
