package simple_interest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    private final CalculatorService calService;

    @Autowired
    public CalculatorController(CalculatorService calService) {
        this.calService = calService;
    }

    @GetMapping("/simple-interest")
    public double calculateSimpleInterest(
            @RequestParam double principal,
            @RequestParam double rate,
            @RequestParam double time) {

        return calService.calculateInterest(principal, rate, time);
    }
}
