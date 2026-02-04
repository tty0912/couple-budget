package com.household.budget.controller;

import com.household.budget.service.ReportService;
import com.household.budget.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ReportService reportService;
    private final TransactionService transactionService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("dashboard", reportService.getDashboardData());
        model.addAttribute("recentTransactions", transactionService.findRecent(5));
        return "index";
    }
}
