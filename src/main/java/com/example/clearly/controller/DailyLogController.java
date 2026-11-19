package com.example.clearly.controller;

import java.security.Principal;
import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.clearly.dto.DailyLogForm;
import com.example.clearly.model.User;
import com.example.clearly.service.DailyLogService;

import jakarta.validation.Valid;

@Controller
public class DailyLogController {
	
	private final DailyLogService dailyLogService;
	
	public DailyLogController(DailyLogService dailyLogService) {
        this.dailyLogService = dailyLogService;
    }
	
	//shows todays form
	@GetMapping("/log/new")
	public String newLog(Principal principal, Model model) {
		User user = dailyLogService.getUser(principal.getName());
		 model.addAttribute("form", dailyLogService.getFormFor(user, LocalDate.now()));
	        model.addAttribute("today", LocalDate.now());
	        model.addAttribute("areas" , DailyLogForm.Areas);
	        return "logForm";
		
		
	}
	
	// receives submitted form
	@PostMapping("/log/save")
	   
    public String saveLog(@Valid @ModelAttribute("form") DailyLogForm form,
                          BindingResult result,
                          Principal principal,
                          Model model,
                          RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("today", LocalDate.now());
            return "logForm";
        }

        User user = dailyLogService.getUser(principal.getName());
        dailyLogService.save(form, user);

        //redirects to home after saving 
        redirect.addFlashAttribute("message", "Your log for " + form.getLogDate() + " was saved.");
        return "redirect:/index";
    }
	

}
