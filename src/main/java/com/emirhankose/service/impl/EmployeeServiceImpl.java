package com.emirhankose.service.impl;

import com.emirhankose.dto.DtoDepartment;
import com.emirhankose.dto.DtoEmployee;
import com.emirhankose.exception.BaseException;
import com.emirhankose.exception.ErrorMessage;
import com.emirhankose.exception.MessageType;
import com.emirhankose.model.Department;
import com.emirhankose.model.Employee;
import com.emirhankose.repository.EmployeeRepository;
import com.emirhankose.service.IEmployeeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public DtoEmployee findEmployeeById(Long id) {
        DtoEmployee dtoEmployee = new DtoEmployee();
        DtoDepartment dtoDepartment = new DtoDepartment();

        Optional <Employee> optional = employeeRepository.findById(id);
        if(optional.isEmpty()) {
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
        }
        Employee employee = optional.get();
        Department department = employee.getDepartment();
        BeanUtils.copyProperties(employee, dtoEmployee);
        BeanUtils.copyProperties(department, dtoDepartment);
        dtoEmployee.setDepartment(dtoDepartment);
        return dtoEmployee;
    }
}
