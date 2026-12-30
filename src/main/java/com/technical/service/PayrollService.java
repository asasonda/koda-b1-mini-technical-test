package com.technical.service;

import java.util.List;

import com.technical.model.ContractEmployee;
import com.technical.model.Employee;
import com.technical.model.PermanentEmployee;

public class PayrollService {
    private PermanentEmployee permanentEmployee;
    private ContractEmployee contractEmployee;
    private long total;

    public long calculateTotalSalary(List<Employee> employees){
        for(int i = 0; i < employees.size(); i++){
            total += employees.get(i).calculateSalary();
        }
        return total;
    }
}
