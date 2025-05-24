package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.service.FeedbackEntryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/feedback/personal-details")
@SessionAttributes("feedbackEntry")
public class PersonalDetailsController {

    private final FeedbackEntryService feedbackEntryService;

    public PersonalDetailsController(FeedbackEntryService feedbackEntryService) {
        this.feedbackEntryService = feedbackEntryService;
    }

    @ModelAttribute("feedbackEntry")
    public FeedbackEntry feedbackEntry() {
        return new FeedbackEntry();
    }

    @GetMapping
    public String showPersonalDetailsForm(Model model) {
        model.addAttribute("feedbackEntry", new FeedbackEntry());
        return "personaldetails";
    }

    @PostMapping
    public String submitPersonalDetails(@ModelAttribute("feedbackEntry") FeedbackEntry feedbackEntry) {
        // Save or update the feedback entry if needed
        return "redirect:/feedback/service-feedback";
    }
}