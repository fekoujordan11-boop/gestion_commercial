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

        // Calcul de la date de fermeture en ajoutant 8 heures à la date de création
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(cash.getOpenCash());
        calendar.add(Calendar.HOUR_OF_DAY, 8);
        cash.setCloseCash(calendar.getTime());


//        if (cash.isCashOpen()) {
//            throw new Exception("La caisse est déjà ouverte.");
//        }

        if (cash.isTempsCashSpend()) {
            throw new Exception("Le temps de vie de la caisse est écoulé.");
        }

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
    public List<Payment> getCashPayment(Long cash_id) {
        Cash cash = cashRepository.findById(cash_id).orElseThrow();
        cash.getPaymentList();
        return paymentRepository.findAll();
    }

    @Override
    public void closeCash(Long cash_id) {
        Cash cash = cashRepository.findById(cash_id).orElseThrow(()-> new ApiRequestException("cette caisse n'existe pas"));
        cash.setStatus(CashStatus.CLOSE);
    }


}

