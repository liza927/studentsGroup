package org.example.config;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handleUncatchedException(Exception exception, Model model) {
        model.addAttribute("errorType", "Системная фатальная ошибка");
        model.addAttribute("errorMessage", exception.getLocalizedMessage());

        return "error";
    }

}

