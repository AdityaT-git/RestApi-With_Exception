package com.jsp.restapiwithexception.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.restapiwithexception.entity.Pen;
import com.jsp.restapiwithexception.exception.NoResourceFoundException;
import com.jsp.restapiwithexception.repository.PenRepo;

@Service
public class PenServiceImpl implements PenService{
	
	@Autowired
	private PenRepo repo;
	@Override
	public Pen addPen(Pen pen) {
		
		return repo.save(pen);
	}
	
	@Override
	public Pen findById(int id) {
		Optional<Pen> byId = repo.findById(id);
		if(byId.isPresent())
		
			return byId.get();
		
		throw new NoResourceFoundException(id+" Pen object is not present");
	}
	@Override
	public Pen updateById(int id, String color) {
		if(repo.findById(id).isPresent()) {
		Pen pen = repo.findById(id).get();
		pen.setColor(color);
		return repo.save(pen);
		}
		throw new NoResourceFoundException(id+" Pen object is not present");
	
	}
	@Override
	public List<Pen> findAll() {
		List<Pen> list = repo.findAll();
		return list;
	}
	@Override
	public void deletePen(int id) {
		Optional<Pen> byId = repo.findById(id);
		if(byId.isPresent())
			
			 repo.delete(byId.get());;
		
		throw new NoResourceFoundException(id+" Pen object is not present");
	}
	
	

}
