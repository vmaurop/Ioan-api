package loancalculator.dto;

public class LoanRequestDto {
    private double principal;
    private double annualInterestRate;
    private int durationYears;

    public LoanRequestDto() { }

    public LoanRequestDto(double principal, double annualInterestRate, int durationYears) {
        this.principal = principal;
        this.annualInterestRate = annualInterestRate;
        this.durationYears = durationYears;
    }

    public double getPrincipal() { return principal; }
    public void setPrincipal(double principal) { this.principal = principal; }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(double annualInterestRate) { this.annualInterestRate = annualInterestRate; }

    public int getDurationYears() { return durationYears; }
    public void setDurationYears(int durationYears) { this.durationYears = durationYears; }
}
