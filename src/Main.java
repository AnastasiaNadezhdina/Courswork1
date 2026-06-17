import java.util.Random;

public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();
        Random rand = new Random();
        for (int i = 0; i < 11; i++) {
            boolean added = book.addEmployee(new Employee("Сотрудник " + (i + 1), (i % 5) + 1, 50 + rand.nextInt(401)));
            System.out.println("Добавление сотрудника " + (i + 1) + ": " + added);
        }
        System.out.println("Список сотрудников:");
        EmployeeBook.printAllEmployees();
        System.out.println("Средняя зарплата: " + EmployeeBook.getMidlSalary());
        System.out.println("Налоги (PROPORTIONAL):");
        EmployeeBook.printTax("PROPORTIONAL");
        System.out.println("Налоги (PROGRESSIVE):");
        EmployeeBook.printTax("PROGRESSIVE");
        System.out.println("Индексация зарплат в отделе 2 на 10%:");
        EmployeeBook.indexDepartmentSalary(2, 10);
        EmployeeBook.printAllEmployees();
        System.out.println("Первый сотрудник отдела 3 с зарплатой выше 100:");
        EmployeeBook.calculateSalaryMaxDep(3, 100);
        System.out.println("Первые 2 сотрудника с зарплатой меньше 200:");
        EmployeeBook.findEmployeesWithLowerSalary(200, 2);
        System.out.println("Есть сотрудник с зарплатой 130? " + book.containsEmployee(new Employee("Новый", 1, 130)));
        System.out.println("Поиск по id = 3: " + book.getEmployeeById(3));
    }
}