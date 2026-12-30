
// QUESTION 2 SAMBUNGAN EMPLOYEE

package com.technical.model;

public class PermanentEmployee extends Employee {
    private long basicSalary;
    private long allowance;

    public PermanentEmployee(String employeeName, long basicSalary, long allowance) {
        super(employeeName);
        if(basicSalary < 0){
            throw new IllegalArgumentException("Tidak boleh kurang dari 0");
        }
        if(allowance < 0){
            throw new IllegalArgumentException("Tidak boleh kurang dari 0");
        }
        
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    public long calculateSalary(){
        long total = basicSalary + allowance;
        return total;
    }
}
