package loancalculator.dto;

public class LoanResponseDto {
    private double monthlyPayment;
    private double totalRepayment;
    private double totalInterest;

    public LoanResponseDto() { }

    public LoanResponseDto(double monthlyPayment, double totalRepayment, double totalInterest) {
        this.monthlyPayment = monthlyPayment;
        this.totalRepayment = totalRepayment;
        this.totalInterest = totalInterest;
    }

    public double getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(double monthlyPayment) { this.monthlyPayment = monthlyPayment; }

    public double getTotalRepayment() { return totalRepayment; }
    public void setTotalRepayment(double totalRepayment) { this.totalRepayment = totalRepayment; }

    public double getTotalInterest() { return totalInterest; }
    public void setTotalInterest(double totalInterest) { this.totalInterest = totalInterest; }
}
