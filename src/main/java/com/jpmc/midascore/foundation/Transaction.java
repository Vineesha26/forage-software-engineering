package com.jpmc.midascore.foundation;

public class Transaction {
    private String senderId;     // username
    private String recipientId;  // username
    private double amount;

    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }

    public String getRecipientId() { return recipientId; }
    public void setRecipientId(String recipientId) { this.recipientId = recipientId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
