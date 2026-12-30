
// QUESTION 2 SAMBUNGAN EMPLOYEE

package com.technical.model;

public class ContractEmployee extends Employee {
    private long workingHours;
    private long hoursRate;

    public ContractEmployee(String employeeName ,long workingHours, long hoursRate) {
        super(employeeName);

        if(workingHours < 0){
            throw new IllegalArgumentException("working hours tidak yang bernilai negatif");
        }
        if(hoursRate < 0){
            throw new IllegalArgumentException("hours rate tidak boleh negative");
        }
        this.workingHours = workingHours;
        this.hoursRate = hoursRate;
    }

    @Override
    public long calculateSalary(){
        long total = workingHours * hoursRate;
        return total;
    }
}
