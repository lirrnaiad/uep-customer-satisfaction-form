package edu.uep.customersatisfactionform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FeedbackAnalysisPageController {

    @GetMapping("/feedback/analysis")
    public String showFeedbackAnalysisPage() {
        return "feedback-analysis"; // Thymeleaf will resolve this to feedback-analysis.html
    }
}