package com.nmswebapp.controller;

import com.nmswebapp.repository.FabricRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalErrorHandler {
    @Autowired
    private FabricRepository fabricRepository;

    @ModelAttribute
    public void addFabricsToModel(Model model) {
        model.addAttribute("fabrics", fabricRepository.findAll());
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public String handleNotFound() {
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleException() {
        return "error";
    }
}
