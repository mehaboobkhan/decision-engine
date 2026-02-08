package com.example.decision_engine.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApplicationRequest {

    private Double income;

    @JsonProperty("number_of_credit_cards")
    private Integer numberOfCreditCards;

    private Integer age;

    @JsonProperty("politically_exposed")
    private Boolean politicallyExposed;

    @JsonProperty("job_industry_code")
    private String jobIndustryCode;

    @JsonProperty("phone_number")
    private String phoneNumber;

    public Double getIncome() {
        return income;
    }

    public void setIncome(Double income) {
        this.income = income;
    }

    public Integer getNumberOfCreditCards() {
        return numberOfCreditCards;
    }

    public void setNumberOfCreditCards(Integer numberOfCreditCards) {
        this.numberOfCreditCards = numberOfCreditCards;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Boolean getPoliticallyExposed() {
        return politicallyExposed;
    }

    public void setPoliticallyExposed(Boolean politicallyExposed) {
        this.politicallyExposed = politicallyExposed;
    }

    public String getJobIndustryCode() {
        return jobIndustryCode;
    }

    public void setJobIndustryCode(String jobIndustryCode) {
        this.jobIndustryCode = jobIndustryCode;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
