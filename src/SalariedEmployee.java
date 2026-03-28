public class SalariedEmployee extends Employee {

    double annualSalary;
    boolean isRetired;

    public SalariedEmployee(String name, String birthDate, String hireDate, double annualSalary) {
        super(name, birthDate, hireDate);
        this.annualSalary = annualSalary;
    }

    @Override
    public double collectPay() {
        double paycheck = annualSalary / 26;
        double adjustedPay = (isRetired) ? paycheck * 0.9 : paycheck; // se isRetired for true, recebe 90% do valor de paycheck, se false, recebe 100%

        return (int) adjustedPay;
    }

    public void retire() {
        terminate("28/03/2026");
        isRetired = true;
    }
}
