package com.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.entity.Emp;
import com.jpa.service  .EmpService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/emp")
@CrossOrigin(origins="https://emp-itab-frontend-2kwg.onrender.com")
public class EmpController {

	@Autowired
	private EmpService service;

	@PostMapping("/add")
	 public Emp add(@RequestBody Emp e) {
		 return service.addEmp(e);
	 }
	
	@GetMapping("/getall")
	public List<Emp> getAll(){
		return service.getAllEmps();
	}
	
	@GetMapping("/getby/{id}")
	public Emp getById(@PathVariable long id) {
		return service.getById(id);
	}
	
	
	@PutMapping("/update/{id}")
	public Emp update(@PathVariable long id,@RequestBody Emp e) {
		return service.updateEmp(id,e);
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable long id) {
		 service.deleteEmp(id);
		 return id+" : Emp deleted Successfully... ";
	}
	
	
}
