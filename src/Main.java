public class Main {

    static void main(String[] args) {
        Employee kaua = new Employee("Kauã", "31/05/2005", "03/02/2025");
        System.out.println(kaua);
        System.out.println("Age = " +  kaua.getAge());
        System.out.println("Pay = " + kaua.collectPay());

        SalariedEmployee gio = new SalariedEmployee("Giovanna", "18/04/2006", "03/12/2025", 35000);

        System.out.println(gio);
        System.out.println("Age = " +  gio.getAge());
        System.out.println("Pay = " + gio.collectPay());

        gio.retire();
        System.out.println("Paycheck after retired = " + gio.collectPay());

        HourlyEmployee robson = new HourlyEmployee("Robson", "16/05/1975", "01/01/2018", 40);
        System.out.println(robson);
        System.out.println("Age = " +  robson.getAge());
        System.out.println("Pay = " + robson.collectPay());
        System.out.println("Doubled paycheck = " + robson.getDoublePay());
    }
}