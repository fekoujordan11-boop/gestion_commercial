package purchase_management.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Reglement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pay_id;
    private Double pay_amount;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date pay_paymentdate;
    private int pay_supplieraccountref;
    private String pay_visa;
    private String pay_object;
    @Enumerated(EnumType.STRING)
    private Statut statut;

//    @OneToOne(mappedBy = "payment")
//    private Invoice invoice;



}
