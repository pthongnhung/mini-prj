package org.example.btthss10.controller;

import jakarta.validation.Valid;
import org.example.btthss10.model.BorrowRequest;
import org.example.btthss10.repository.FakeDatabase;
import org.example.btthss10.service.BorrowService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private BorrowService service = new BorrowService();

    // ================= HOME =================
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("devices", FakeDatabase.devices);
        return "home";
    }

    // ================= FORM =================
    @GetMapping("/borrow/{id}")
    public String form(@PathVariable("id") int id, Model model) {
        model.addAttribute("request", new BorrowRequest());
        model.addAttribute("deviceId", id);
        return "form";
    }

    // ================= SUBMIT =================
    @PostMapping("/borrow")
    public String submit(
            @Valid @ModelAttribute("request") BorrowRequest req,
            BindingResult result,
            @RequestParam("deviceId") int deviceId,
            Model model
    ) {

        // ===== VALIDATE DATE (tránh null crash) =====
        if (req.getStartDate() != null && req.getEndDate() != null) {
            if (!service.checkDate(req)) {
                result.rejectValue("endDate", null, "Ngày trả phải sau ngày nhận");
            }
        }

        // ===== VALIDATE QUANTITY =====
        if (!service.checkQuantity(deviceId, req.getQuantity())) {
            result.rejectValue("quantity", null, "Vượt quá tồn kho");
        }

        // ===== HANDLE ERROR =====
        if (result.hasErrors()) {
            // QUAN TRỌNG: phải truyền lại deviceId
            model.addAttribute("deviceId", deviceId);
            return "form";
        }

        // ===== SUCCESS =====
        return "redirect:/?success=true";
    }
}