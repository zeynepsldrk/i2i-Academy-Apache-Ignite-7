package com.example.ignite;

public class Subscriber {
    private String customerId;
    private Double dataUsage;
    private Integer smsUsage;
    private Integer callUsage;

    public Subscriber(String customerId, Double dataUsage, Integer smsUsage, Integer callUsage) {
        this.customerId = customerId;
        this.dataUsage = dataUsage;
        this.smsUsage = smsUsage;
        this.callUsage = callUsage;
    }

    public String getCustomerId() { return customerId; }
    public Double getDataUsage() { return dataUsage; }
    public Integer getSmsUsage() { return smsUsage; }
    public Integer getCallUsage() { return callUsage; }

    @Override
    public String toString() {
        return String.format("Subscriber{id='%s', data=%.2fMB, sms=%d, call=%d dk}", 
            customerId, dataUsage, smsUsage, callUsage);
    }
}
