package com.jas.erp.sales.service.implement;

import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.sales.DTO.CashDTO;
import com.jas.erp.sales.Enums.CashStatus;
import com.jas.erp.sales.model.Cash;
import com.jas.erp.sales.model.Payment;
import com.jas.erp.sales.repository.CashRepository;
import com.jas.erp.sales.repository.PaymentRepository;
import com.jas.erp.sales.service.CashService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional

public class CashServiceImpl implements CashService {

    private final CashRepository cashRepository;
    private final PaymentRepository paymentRepository;
    private Date startDate; // Date de début de la caisse (dans l'année en cours)
    private Date endDate;   // Date de fin de la caisse (dans l'année en cours)




    public CashServiceImpl(CashRepository cashRepository, CommandeRepository commandRepository, CommandeDetailsRepository commandeDetailsRepository, PaymentRepository paymentRepository) {
        this.cashRepository = cashRepository;

        this.paymentRepository = paymentRepository;
    }


    @Override
    public Cash createCash(CashDTO cashDTO) throws Exception {

        Cash cash = new Cash();
        cash.setCashBalance(0.0);
        cash.setCSH_entries(0.0);
        cash.setCSH_outflows(0.0);
        cash.setCashCode(UUID.randomUUID());
        cash.setStatus(CashStatus.OPEN);
        cash.setOpenCash(new Date());

//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(cash.getOpenCash());
//        calendar.add(Calendar.YEAR, 1);
//        cash.setCloseCash(calendar.getTime());

//        if (cash.isTempsCashSpend()) {
//            throw new Exception("Le temps de vie de la caisse est écoulé.");
//        }

        // Si la caisse n'est pas ouverte et le temps de vie n'est pas écoulé, on procède à la création/ouverture de la caisse.
        if (cash.getOpenCash() == null) {
            cash.openCash();
        }

        Cash updatedCash = cashRepository.save(cash); // Enregistrement de la caisse dans le repository (à adapter en fonction de votre code)

        return updatedCash;
    }

    @Override
    public Optional<Cash> getCash(Long cash_id) {
        return cashRepository.findById(cash_id);
    }

    @Override
    public List<Payment> getCashPayment(Long cash_id,Date startDate, Date endDate) {
        Cash cash = cashRepository.findById(cash_id).orElseThrow(()-> new ApiRequestException("cash don't exist"));

        // Vérifier si la caisse est valide pour l'année en cours
        Date currentDate = new Date();
        if (currentDate.before(this.startDate) || currentDate.after(this.endDate)) {
            throw new ApiRequestException("La caisse n'est pas accessible pour l'année en cours.");
        }
        // Filtrer les transactions pour la période donnée
        List<Payment> payments = new ArrayList<>();
        for (Payment payment : payments) {
            Date timestamp = payment.getTimestamp();
            if (!timestamp.before(startDate) && !timestamp.after(endDate)) {
                payments.add(payment);
            }
        }
        cash.getPaymentList();
        return payments;
    }

    @Override
    public void closeCash(Long cash_id) {
        Cash cash = cashRepository.findById(cash_id).orElseThrow(()-> new ApiRequestException("cette caisse n'existe pas"));
        cash.setStatus(CashStatus.CLOSE);
    }


}

