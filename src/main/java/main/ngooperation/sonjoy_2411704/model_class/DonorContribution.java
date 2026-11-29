package main.ngooperation.sonjoy_2411704.model_class;

import java.time.LocalDate;

public class DonorContribution {

    private Integer transactionId,amount;
    private String donorName,project,paymentMethod;
    private LocalDate contributionDate;

    public DonorContribution(Integer transactionId, Integer amount, String donorName, String project, String paymentMethod, LocalDate contributionDate) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.donorName = donorName;
        this.project = project;
        this.paymentMethod = paymentMethod;
        this.contributionDate = contributionDate;
    }

    public Integer getTransactionId() {
        return transactionId;
    }

    public Integer getAmount() {
        return amount;
    }

    public String getDonorName() {
        return donorName;
    }

    public String getProject() {
        return project;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDate getContributionDate() {
        return contributionDate;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public void setContributionDate(LocalDate contributionDate) {
        this.contributionDate = contributionDate;
    }

    @Override
    public String toString() {
        return "DonorContribution{" +
                "transactionId=" + transactionId +
                ", amount=" + amount +
                ", donorName='" + donorName + '\'' +
                ", project='" + project + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", contributionDate=" + contributionDate +
                '}';
    }


}
