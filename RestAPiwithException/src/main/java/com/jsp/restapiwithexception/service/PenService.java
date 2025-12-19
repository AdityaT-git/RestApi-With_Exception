package com.jsp.restapiwithexception.service;

import java.util.List;

import com.jsp.restapiwithexception.entity.Pen;

public interface PenService {
	
	public Pen addPen(Pen pen);

	public Pen findById(int id);
	
	public Pen updateById(int id, String color);
	
	public List<Pen> findAll();
	
	public void deletePen(int id);
}
