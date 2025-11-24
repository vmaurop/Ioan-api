package loancalculator.service;

import jakarta.enterprise.context.ApplicationScoped;
import loancalculator.dto.LoanRequestDto;
import loancalculator.dto.LoanResponseDto;


@ApplicationScoped
public class LoanCalculatorService {

    public LoanResponseDto calculateLoan(LoanRequestDto request) {
        double principal = request.getPrincipal();
        double annualRate = request.getAnnualInterestRate();
        int years = request.getDurationYears();

        int months = years * 12;
        double monthlyRate = annualRate / 12.0 / 100.0;

        double monthlyPayment = (principal * monthlyRate) /
                (1.0 - Math.pow(1.0 + monthlyRate, -months));

        double totalRepayment = monthlyPayment * months;
        double totalInterest = totalRepayment - principal;

        return new LoanResponseDto(round(monthlyPayment), round(totalRepayment), round(totalInterest));
    }

    private double round(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
