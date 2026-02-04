package com.household.budget.controller;

import com.household.budget.entity.Transaction;
import com.household.budget.entity.TransactionType;
import com.household.budget.service.CategoryService;
import com.household.budget.service.MemberService;
import com.household.budget.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;

@Controller
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final CategoryService categoryService;
    private final MemberService memberService;

    @GetMapping
    public String list(@RequestParam(required = false) Integer year,
                       @RequestParam(required = false) Integer month,
                       Model model) {
        LocalDate now = LocalDate.now();
        int targetYear = year != null ? year : now.getYear();
        int targetMonth = month != null ? month : now.getMonthValue();

        model.addAttribute("transactions", transactionService.findByMonth(targetYear, targetMonth));
        model.addAttribute("year", targetYear);
        model.addAttribute("month", targetMonth);
        model.addAttribute("prevYear", targetMonth == 1 ? targetYear - 1 : targetYear);
        model.addAttribute("prevMonth", targetMonth == 1 ? 12 : targetMonth - 1);
        model.addAttribute("nextYear", targetMonth == 12 ? targetYear + 1 : targetYear);
        model.addAttribute("nextMonth", targetMonth == 12 ? 1 : targetMonth + 1);

        return "transaction/list";
    }

    @GetMapping("/new")
    public String newForm(@RequestParam(required = false) String type, Model model) {
        Transaction transaction = new Transaction();
        transaction.setDate(LocalDate.now());

        TransactionType transactionType = "INCOME".equals(type) ? TransactionType.INCOME : TransactionType.EXPENSE;
        transaction.setType(transactionType);

        model.addAttribute("transaction", transaction);
        model.addAttribute("categories", categoryService.findByType(transactionType));
        model.addAttribute("members", memberService.findAll());
        model.addAttribute("types", TransactionType.values());
        model.addAttribute("isNew", true);

        return "transaction/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Transaction transaction = transactionService.findById(id);

        model.addAttribute("transaction", transaction);
        model.addAttribute("categories", categoryService.findByType(transaction.getType()));
        model.addAttribute("members", memberService.findAll());
        model.addAttribute("types", TransactionType.values());
        model.addAttribute("isNew", false);

        return "transaction/form";
    }

    @PostMapping
    public String save(@ModelAttribute Transaction transaction,
                       @RequestParam Long categoryId,
                       @RequestParam Long memberId) {
        transaction.setCategory(categoryService.findById(categoryId));
        transaction.setMember(memberService.findById(memberId));

        transactionService.save(transaction);

        return "redirect:/transactions?year=" + transaction.getDate().getYear() +
                "&month=" + transaction.getDate().getMonthValue();
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        Transaction transaction = transactionService.findById(id);
        int year = transaction.getDate().getYear();
        int month = transaction.getDate().getMonthValue();

        transactionService.delete(id);

        return "redirect:/transactions?year=" + year + "&month=" + month;
    }

    @GetMapping("/categories")
    @ResponseBody
    public java.util.List<com.household.budget.entity.Category> getCategoriesByType(@RequestParam TransactionType type) {
        return categoryService.findByType(type);
    }
}
