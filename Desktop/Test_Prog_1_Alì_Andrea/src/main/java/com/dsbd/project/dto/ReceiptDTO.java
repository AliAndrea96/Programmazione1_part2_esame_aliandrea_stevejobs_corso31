package com.dsbd.project.dto;

import java.math.BigDecimal;

public class ReceiptDTO {
    private Integer userId;
    private Integer tripId;
    private BigDecimal addebito;
    private BigDecimal saldoResiduo;

    public ReceiptDTO(Integer userId, Integer tripId, BigDecimal addebito, BigDecimal saldoResiduo) {
        this.userId = userId;
        this.tripId = tripId;
        this.addebito = addebito;
        this.saldoResiduo = saldoResiduo;
    }

    public ReceiptDTO() {}

    // Getter e Setter omessi per brevità in questa sezione, ma sono nel codice precedente.
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getTripId() { return tripId; }
    public void setTripId(Integer tripId) { this.tripId = tripId; }
    public BigDecimal getAddebito() { return addebito; }
    public void setAddebito(BigDecimal addebito) { this.addebito = addebito; }
    public BigDecimal getSaldoResiduo() { return saldoResiduo; }
    public void setSaldoResiduo(BigDecimal saldoResiduo) { this.saldoResiduo = saldoResiduo; }
}