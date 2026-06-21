package br.com.faculdade.model;

import java.util.Date;

public class Orders {
    private int ordNo;
    private double purchAmt;
    private Date ordDate;
    private int customerId;
    private int salesmanId;
    
    // Variáveis extras para guardar os nomes (ajuda muito na hora de mostrar na tabela!)
    private String customerName;
    private String salesmanName;

    // Getters e Setters
    public int getOrdNo() { return ordNo; }
    public void setOrdNo(int ordNo) { this.ordNo = ordNo; }

    public double getPurchAmt() { return purchAmt; }
    public void setPurchAmt(double purchAmt) { this.purchAmt = purchAmt; }

    public Date getOrdDate() { return ordDate; }
    public void setOrdDate(Date ordDate) { this.ordDate = ordDate; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getSalesmanId() { return salesmanId; }
    public void setSalesmanId(int salesmanId) { this.salesmanId = salesmanId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getSalesmanName() { return salesmanName; }
    public void setSalesmanName(String salesmanName) { this.salesmanName = salesmanName; }
}