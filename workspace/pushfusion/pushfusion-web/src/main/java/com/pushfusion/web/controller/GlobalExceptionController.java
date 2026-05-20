package com.pushfusion.web.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import com.pushfusion.web.exception.CustomGenericException;

@ControllerAdvice
public class GlobalExceptionController {
	@ExceptionHandler(CustomGenericException.class)
	public ModelAndView handleCustomException(CustomGenericException ex) {
		ModelAndView model = new ModelAndView("error");
		model.addObject("errCode", ex.getErrCode());
		model.addObject("errMsg", ex.getErrMsg());
		return model;
	}

	@ExceptionHandler(Exception.class)
	public ModelAndView handleAllException(Exception ex) {
		ModelAndView model = new ModelAndView("error");
		if(ex.getStackTrace() != null) {
			model.addObject("errStackTrace", stackTraceToString(ex.getStackTrace()));
		}
		model.addObject("errMsg", ex.getLocalizedMessage());
		if(ex.getClass() != null) {
			model.addObject("errClass", ex.getClass().toString());
		}
		if(ex.getCause() != null) {
			model.addObject("errCause", ex.getCause().toString());
		}
		return model;
	}
	
	private String stackTraceToString(StackTraceElement[] stack) {
	    String exception = "";
	    for (StackTraceElement s : stack) {
	        exception = exception + s.toString() + "\n\t\t";
	    }
	    return exception;
	}
}
