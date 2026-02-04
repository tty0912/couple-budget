package com.household.budget.controller;

import com.household.budget.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/monthly")
    public String monthlyReport(@RequestParam(required = false) Integer year,
                                @RequestParam(required = false) Integer month,
                                Model model) {
        LocalDate now = LocalDate.now();
        int targetYear = year != null ? year : now.getYear();
        int targetMonth = month != null ? month : now.getMonthValue();

        ReportService.MonthlyReport report = reportService.getMonthlyReport(targetYear, targetMonth);

        model.addAttribute("report", report);
        model.addAttribute("year", targetYear);
        model.addAttribute("month", targetMonth);
        model.addAttribute("prevYear", targetMonth == 1 ? targetYear - 1 : targetYear);
        model.addAttribute("prevMonth", targetMonth == 1 ? 12 : targetMonth - 1);
        model.addAttribute("nextYear", targetMonth == 12 ? targetYear + 1 : targetYear);
        model.addAttribute("nextMonth", targetMonth == 12 ? 1 : targetMonth + 1);

        return "report/monthly";
    }
}
