package com.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.entity.Emp;

public interface EmpRepository extends JpaRepository<Emp,Long>{

}
