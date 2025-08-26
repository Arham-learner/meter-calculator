package com.arham.meter_calculator.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MeterCalculator {

    @PostMapping("/calculate")
    public String calculateBill(
        @RequestParam("main_units") double mainUnits,
        @RequestParam("prev_units") double prevUnits,
        @RequestParam("curr_units") double currUnits,
        @RequestParam("bill_amount") double billAmount,
        Model model
    ) {
        // Validation
        if (mainUnits == 0 || billAmount == 0 || currUnits == 0) {
            model.addAttribute("error", "Invalid input values! Please try again.");
            return "error";
        }

        // Sub meter units
        double subUnits = currUnits - prevUnits;
        if (mainUnits < subUnits) {
            model.addAttribute("error", "Sub meter units cannot be greater than main meter units!");
            return "error";
        }

        // Rate per unit
        double ratePerUnit = billAmount / mainUnits;

        // Rent & Owner share
        double rentBill = ratePerUnit * subUnits;
        double ownerBill = (mainUnits - subUnits) * ratePerUnit;

        // Pass results to view
        model.addAttribute("ratePerUnit", ratePerUnit);
        model.addAttribute("rentBill", rentBill);
        model.addAttribute("ownerBill", ownerBill);
        model.addAttribute("subUnits", subUnits);

        return "result"; // result.html
    }
}
