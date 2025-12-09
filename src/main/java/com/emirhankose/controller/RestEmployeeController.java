package com.emirhankose.controller;

import com.emirhankose.dto.DtoEmployee;
import com.emirhankose.model.RootEntity;

public interface RestEmployeeController {

    public RootEntity<DtoEmployee> findEmployeeById(Long id);



}
