package ra.edu.ex04.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import ra.edu.ex04.model.SellerForm;

@Controller
@RequestMapping("/seller")
@SessionAttributes("sellerForm")
public class SellerController {
    // Khởi tạo object trong session
    @ModelAttribute("sellerForm")
    public SellerForm createForm() {
        return new SellerForm();
    }

    //  BƯỚC 1
    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("sellerForm") SellerForm form) {
        return "redirect:/seller/step2";
    }

    // BƯỚC 2
    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("sellerForm") SellerForm form) {
        return "redirect:/seller/step3";
    }

    // BƯỚC 3
    @GetMapping("/step3")
    public String step3(@ModelAttribute("sellerForm") SellerForm form, Model model) {
        model.addAttribute("data", form);
        return "step3";
    }

    @PostMapping("/finish")
    public String finish(
            @ModelAttribute("sellerForm") SellerForm form,
            SessionStatus status
    ) {
        //  Lưu DB tại đây (giả lập)
        System.out.println("SAVE DB: " + form.getName());

        // DỌN SESSION
        status.setComplete();

        return "redirect:/success";
    }
}
