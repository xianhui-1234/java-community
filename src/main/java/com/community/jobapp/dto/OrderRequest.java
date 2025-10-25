package com.community.jobapp.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class OrderRequest {

    @NotBlank
    private String jobId;

    @NotBlank
    private String takerId;

    @NotBlank
    private String publisherId;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal amount;

    private boolean escrowed;

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getTakerId() {
        return takerId;
    }

    public void setTakerId(String takerId) {
        this.takerId = takerId;
    }

    public String getPublisherId() {
        return publisherId;
    }

    public void setPublisherId(String publisherId) {
        this.publisherId = publisherId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public boolean isEscrowed() {
        return escrowed;
    }

    public void setEscrowed(boolean escrowed) {
        this.escrowed = escrowed;
    }
}
