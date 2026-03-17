package com.jpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jpa.entity.Emp;
import com.jpa.repository.EmpRepository;

@Service
public class EmpService {
	
	@Autowired
	private EmpRepository repository;

	public Emp addEmp(Emp e) {
		return repository.save(e); 
	}

	public List<Emp> getAllEmps() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	public Emp getById(long id) {
		// TODO Auto-generated method stub
		return repository.getById(id);
	}

	public Emp updateEmp(long id, Emp e) {
		Emp ue=getById(id);
		ue.setName(e.getName());
		ue.setDesg(e.getDesg());
		ue.setSalary(e.getSalary());
		
		return repository.save(ue);
	}

	public void deleteEmp(long id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
	}
}

