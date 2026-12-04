package com.example.adventofcode;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;

@Controller
public class HomeController {
    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    private final SolverService solverService;

    HomeController(SolverService solverService) {
        this.solverService = solverService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("formData", new FormData());
        logger.info("Index page loaded");
        return "index";
    }

    @PostMapping("/")
    public String solve(@Valid @ModelAttribute FormData formData,
                        BindingResult result,
                        Model model) {
        logger.info("Solving day {} with file {}", formData.getDay(), formData.getFile().getOriginalFilename());
        if (result.hasErrors()) {
            return "index";
        }
        Solution solution = null;
        try {
            Integer dayToSolve = formData.getDay();
            solution = solverService.solveDay(dayToSolve, formData.getFile().getBytes());
        } catch (IOException e) {
            logger.error("Error solving day {} with file {}", formData.getDay(), formData.getFile().getOriginalFilename(), e.getCause());
        }
        model.addAttribute("solution", solution);
        return "index";
    }
}
