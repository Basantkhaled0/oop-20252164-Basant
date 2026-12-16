public class Main {

    static class Employee {
        protected String name;
        protected double baseSalary;

        public Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public double calculatePay() {
            return baseSalary;
        }

        public double calculatePay(double bonus) {
            return baseSalary + bonus;
        }

        public String getDetails() {
            return "Name: " + name + ", Base Salary: " + baseSalary;
        }
    }

    static class Manager extends Employee {
        private String department;
        private double bonus;

        public Manager(String name, double baseSalary, String department, double bonus) {
            super(name, baseSalary);
            this.department = department;
            this.bonus = bonus;
        }

        @Override
        public double calculatePay() {
            return baseSalary + bonus;
        }

        @Override
        public String getDetails() {
            return super.getDetails() + ", Department: " + department + ", Bonus: " + bonus;
        }

        public String getDepartment() {
            return department;
        }
    }

    static class Developer extends Employee {
        private String programmingLanguage;

        public Developer(String name, double baseSalary, String lang) {
            super(name, baseSalary);
            this.programmingLanguage = lang;
        }

        @Override
        public double calculatePay() {
            return baseSalary * 1.10;   // 10% technical allowance
        }

        @Override
        public String getDetails() {
            return super.getDetails() + ", Language: " + programmingLanguage;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Developer)) return false;
            Developer other = (Developer) o;
            return programmingLanguage.equals(other.programmingLanguage)
                    && baseSalary == other.baseSalary;
        }

        public String getProgrammingLanguage() {
            return programmingLanguage;
        }
    }

    public static void processEmployee(Employee emp) {
        System.out.println(emp.getDetails());
        System.out.println("Pay: " + emp.calculatePay());

        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            System.out.println("Department: " + m.getDepartment());
        } else if (emp instanceof Developer) {
            Developer d = (Developer) emp;
            System.out.println("Language: " + d.getProgrammingLanguage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Manager managerObj = new Manager("Sara", 8000, "IT", 1500);
        Developer devObj = new Developer("Ali", 5000, "Java");

        processEmployee(managerObj);
        processEmployee(devObj);       

        Developer dev1 = new Developer("Omar", 6000, "Java");
        Developer dev2 = new Developer("Omar", 6000, "Java");

        System.out.println("dev1 == dev2      : " + (dev1 == dev2));
        System.out.println("dev1.equals(dev2) : " + dev1.equals(dev2));
    }
}