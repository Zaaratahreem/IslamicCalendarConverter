package com.zaara.islamiccalender;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class ConverterController {

    @GetMapping("/")
    public String index() {
        return "index"; // points to index.html
    }

    @PostMapping("/convert")
    public String convertDate(@RequestParam("gregorianDate") String gregorianDate, Model model) {

        // Simple conversion placeholder (real conversion requires Hijri library or algorithm)
        String hijriDate = convertToHijri(gregorianDate);

        model.addAttribute("gregorian", gregorianDate);
        model.addAttribute("hijri", hijriDate);

        return "result"; // points to result.html
    }

    // Dummy conversion method (for demo)
    private String convertToHijri(String gregorianDate) {
        // You can later replace this with a proper Hijri conversion library
        // For now, just return a fixed placeholder
        return "28 Rabi al-Akhir 1447";
    }
}
