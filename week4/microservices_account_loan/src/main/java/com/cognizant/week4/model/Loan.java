package com.cognizant.week4.model;

public class Loan {
    private String loanId;
    private String loanType;
    private Double amount;

    public Loan() {}

    public Loan(String loanId, String loanType, Double amount) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.amount = amount;
    }

    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }

    public String getLoanType() { return loanType; }
    public void setLoanType(String loanType) { this.loanType = loanType; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}
