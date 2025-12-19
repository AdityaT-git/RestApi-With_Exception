package com.jsp.restapiwithexception.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.restapiwithexception.entity.Pen;

public interface PenRepo  extends JpaRepository<Pen, Integer>{

}
