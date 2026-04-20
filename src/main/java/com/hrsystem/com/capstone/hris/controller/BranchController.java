package com.hrsystem.com.capstone.hris.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hrsystem.com.capstone.hris.entity.Branch;
import com.hrsystem.com.capstone.hris.repository.BranchRepository;

@Controller
@RequestMapping("/admin/branches")
public class BranchController {

    private final BranchRepository branchRepository;

    public BranchController(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("branches", branchRepository.findAll());
        return "admin/branches/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("branch", new Branch());
        model.addAttribute("isEdit", false);
        return "admin/branches/form";
    }

    @PostMapping
    public String save(@ModelAttribute("branch") Branch branch, RedirectAttributes redirectAttributes) {
        Optional<Branch> existing = branchRepository.findByCode(branch.getCode());
        if (existing.isPresent() && (branch.getId() == null || !existing.get().getId().equals(branch.getId()))) {
            redirectAttributes.addFlashAttribute("error", "Branch code already exists.");
            return branch.getId() == null ? "redirect:/admin/branches/new"
                    : "redirect:/admin/branches/" + branch.getId() + "/edit";
        }

        branchRepository.save(branch);
        redirectAttributes.addFlashAttribute("success", "Branch saved successfully.");
        return "redirect:/admin/branches";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return branchRepository.findById(id).map(branch -> {
            model.addAttribute("branch", branch);
            model.addAttribute("isEdit", true);
            return "admin/branches/form";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("error", "Branch not found.");
            return "redirect:/admin/branches";
        });
    }

    @PostMapping("/{id}/toggle")
    public String toggleStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        return branchRepository.findById(id).map(branch -> {
            branch.setActive(!branch.isActive());
            branchRepository.save(branch);
            redirectAttributes.addFlashAttribute("success", "Branch status updated.");
            return "redirect:/admin/branches";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("error", "Branch not found.");
            return "redirect:/admin/branches";
        });
    }
}
