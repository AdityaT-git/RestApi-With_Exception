package com.jsp.restapiwithexception.exception;

public class NoResourceFoundException extends RuntimeException{
	
		String message;
		
		public NoResourceFoundException(String message) {
			super(message);
		}
}
