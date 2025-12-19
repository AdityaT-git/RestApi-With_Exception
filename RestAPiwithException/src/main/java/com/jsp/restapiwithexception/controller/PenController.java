package com.jsp.restapiwithexception.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.restapiwithexception.entity.Pen;
import com.jsp.restapiwithexception.service.PenService;

@RestController
public class PenController {
	
	@Autowired
	private PenService ser;
	
	@PostMapping("/add")
	public ResponseEntity<Pen> savePen(@RequestBody Pen pen)
	{
		return new ResponseEntity<Pen>(ser.addPen(pen), HttpStatus.CREATED);
	}
	
	@GetMapping("/find/{id}")
	public ResponseEntity<Pen> findPen(@PathVariable int id)
	{
		return new ResponseEntity<Pen>(ser.findById(id), HttpStatus.OK);
	}
	
	@PatchMapping("/up/{id}")
	public ResponseEntity<Pen> updatePenByColor(@PathVariable int id, @RequestParam String color)
	{
		return new ResponseEntity<Pen>(ser.updateById(id, color), HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Pen>> findAllPen()
	{
		return new ResponseEntity<List<Pen>>(ser.findAll(), HttpStatus.FOUND);
	}

	@DeleteMapping("/del/{id}")
	public ResponseEntity<Pen> deletePenById(@PathVariable int id)
	{
		return new ResponseEntity<Pen>(HttpStatus.NO_CONTENT);
	}
	
}
