package com.jas.erp.sales.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.sales.Enums.CashStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cash {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cash_id;
    private double cashBalance;
    private UUID cashCode;
    private Date closeCash;
    private Date openCash;
    private double CSH_entries;
    @Enumerated(value = EnumType.STRING)
    private CashStatus status;
    private double CSH_outflows;
    @OneToMany(mappedBy = "cash")
    @JsonManagedReference
    private List<Payment> paymentList;

    public void openCash() {
        this.openCash = new Date();
        this.status = CashStatus.OPEN;
    }

    public boolean isTempsCashSpend() {
        Date now = new Date();
        long tempsOuvertureMillis = openCash.getTime();
        long tempsCouleMillis = now.getTime() - tempsOuvertureMillis;
        long tempsCaseMillis = 8 * 60 * 60 * 1000; // 8 heures en millisecondes

        return tempsCouleMillis >= tempsCaseMillis;
    }

    public boolean isCashOpen() {
        return this.status == CashStatus.OPEN && !isTempsCashSpend();
    }

     //Getter et Setter pour paymentList
    public List<Payment> getPaymentList() {
        return paymentList;
    }

    public void setPaymentList(List<Payment> paymentList) {
        this.paymentList = paymentList;
    }

}
