package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.FeedbackEntry;
import edu.uep.customersatisfactionform.model.ServiceRequested;
import edu.uep.customersatisfactionform.model.Suggestion;
import edu.uep.customersatisfactionform.repository.ServiceRequestedRepository;
import edu.uep.customersatisfactionform.service.FeedbackEntryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/feedback/service-feedback")
@SessionAttributes("feedbackEntry")
public class FeedbackController {

    private final FeedbackEntryService feedbackEntryService;
    private final ServiceRequestedRepository serviceRequestedRepository;

    public FeedbackController(FeedbackEntryService feedbackEntryService, ServiceRequestedRepository serviceRequestedRepository) {
        this.feedbackEntryService = feedbackEntryService;
        this.serviceRequestedRepository = serviceRequestedRepository;
    }

    @GetMapping
    public String showFeedbackForm(@ModelAttribute("feedbackEntry") FeedbackEntry feedbackEntry, Model model) {
        model.addAttribute("feedbackEntry", feedbackEntry);
        return "feedback";
    }

    @PostMapping
    public String submitFeedback(@ModelAttribute("feedbackEntry") FeedbackEntry feedbackEntry) {
        // Create and associate the ServiceRequested entity
        ServiceRequested serviceRequested = new ServiceRequested();
        serviceRequested.setText(feedbackEntry.getServiceRequested().getText());
        serviceRequested.setFeedbackEntry(feedbackEntry);
        feedbackEntry.setServiceRequested(serviceRequested);

        // Create and associate the Suggestion entity
        Suggestion suggestion = new Suggestion();
        suggestion.setText(feedbackEntry.getSuggestion().getText());
        suggestion.setFeedbackEntry(feedbackEntry);
        feedbackEntry.setSuggestion(suggestion);

        // Save the FeedbackEntry (cascades will handle ServiceRequested and Suggestion)
        feedbackEntryService.saveFeedbackEntry(feedbackEntry);

        return "redirect:/feedback/service-feedback?success";
    }
}