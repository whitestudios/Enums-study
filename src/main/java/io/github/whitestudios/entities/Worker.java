package io.github.whitestudios.entities;

import io.github.whitestudios.enums.WorkerLevel;

import java.util.List;

public class Worker {
    private String name;
    private WorkerLevel level;
    private Double baseSalary;
    private List<HourContract> contracts;
    private Department department;

    public Worker(String name, WorkerLevel level, Double baseSalary, List<HourContract> contracts, Department department) {
        this.name = name;
        this.level = level;
        this.baseSalary = baseSalary;
        this.contracts = contracts;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public WorkerLevel getLevel() {
        return level;
    }

    public void setLevel(WorkerLevel level) {
        this.level = level;
    }

    public Double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public List<HourContract> getContracts() {
        return contracts;
    }

    public void setContracts(List<HourContract> contracts) {
        this.contracts = contracts;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void addContract(HourContract contract){
        contracts.add(contract);
    }

    public void removeContract(HourContract contract){
        contracts.remove(contract);
    }

    public Double income(Integer year, Integer month){
        double sum = 0;
        for(HourContract c: contracts){
            if(c.getDate().getYear() == year && c.getDate().getMonthValue() == month){
                sum += c.totalValue();
            }
        }
        return baseSalary + sum;
    }

}
