class Employee {

    private int id;
    private String name;
    private double basicSalary;

    public Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateHRA() {
        return basicSalary * 0.20;
    }

    public double calculateDA() {
        return basicSalary * 0.10;
    }

    public double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }

    public void displayEmployee() {
        System.out.println("-----------------------------------");
        System.out.println("Employee ID      : " + id);
        System.out.println("Employee Name    : " + name);
        System.out.println("Basic Salary     : " + basicSalary);
        System.out.println("HRA (20%)        : " + calculateHRA());
        System.out.println("DA (10%)         : " + calculateDA());
        System.out.println("Gross Salary     : " + calculateGrossSalary());
        System.out.println("-----------------------------------");
    }
}