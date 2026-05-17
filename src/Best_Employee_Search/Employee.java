package Best_Employee_Search;

class Employee {

    String name;
    int salary;
    int experience;

    Employee(String name, int salary, int experience) {
        this.name = name;
        this.salary = salary;
        this.experience = experience;
    }

    @Override
    public String toString() {
        return name + " salary:" + salary +
                " exp:" + experience;
    }
}