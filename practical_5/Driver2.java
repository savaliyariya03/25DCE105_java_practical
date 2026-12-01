public class Driver2 {
    public static void main(String[] args) {
        Employee[] employees = {
            new FullTime("E101", "Riya", 60000),
            new PartTime("E102","Nidhi",40, 500),
            new Intern("E103","Palsi",15000),
            new FullTime("E104","Hardi",75000)
        };
        double totalSalary = 0;
        for(Employee emp : employees)
        {
            double sal = emp.monthlySalary();
            totalSalary += sal;
            System.out.printf("%s (%s): %.2fRs.", emp.getName(), emp.getId(), sal);
            if(emp instanceof Intern intern)
            {
                System.out.println(" [Note: Eligible for mentorship certificate]");
            }
            System.out.println();
        }
        System.out.printf("%nTotal Payroll: %.2f%n", totalSalary);
    }
}
