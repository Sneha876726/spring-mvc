package com.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bean.EmployeeBean;
import com.dao.EmployeeEntity_I;

@Service("serv")
public class EmployeeServiceImpl implements EmployeeService_I {
	@Autowired
	EmployeeEntity_I emp_dao;


	@Override
	@Transactional
	public boolean create(EmployeeBean eb) {
		// TODO Auto-generated method stub

		return emp_dao.create(eb);
	}


	@Override
	@Transactional
	public List<EmployeeBean> getAllRecs() {
		// TODO Auto-generated method stub
		return emp_dao.getAllRecs();
		//return null;
	}

}