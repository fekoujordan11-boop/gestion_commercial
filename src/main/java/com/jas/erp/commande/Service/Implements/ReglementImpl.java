package com.jas.erp.commande.Service.Implements;

import com.jas.erp.PersonnalAccount.Model.AccountDetails;
import com.jas.erp.PersonnalAccount.Repository.AccountDetailsRepo;
import com.jas.erp.commande.DTO.ReglementDTO;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Facture;
import com.jas.erp.commande.Models.Reglement;
import com.jas.erp.commande.Enums.Statut;
import com.jas.erp.commande.Repository.FactureRepository;
import com.jas.erp.commande.Repository.ReglementRepository;
import com.jas.erp.commande.Service.ReglementService;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.color.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.VerticalAlignment;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static com.jas.erp.PersonnalAccount.Enum.TransactionType.*;
import static com.jas.erp.commande.Enums.Statut.CONFIRMED;
import static com.jas.erp.commande.Enums.Statut.PAY;

@RequiredArgsConstructor
@Service
public class ReglementImpl implements ReglementService {
    private  final ReglementRepository reglementRepository;
    private final FactureRepository factureRepository;
    private final AccountDetailsRepo detailsRepo;

    @Override
    public Reglement create(ReglementDTO reglementDTO,long custId,long supId) throws Exception {

        Reglement pay = new Reglement();
        AccountDetails accountCustomer = detailsRepo.findById(custId).orElseThrow(EntityNotFoundException::new);
        AccountDetails accountSupplier = detailsRepo.findById(supId).orElseThrow(EntityNotFoundException::new);
        Facture facture = factureRepository.findById(reglementDTO.getFacture()).orElseThrow(EntityNotFoundException::new);
        if (facture.getStatut() == PAY) {
            throw new Exception("La facture est déjà réglée en totalité. Aucun paiement supplémentaire n'est autorisé.");
        }
        pay.setAmount(reglementDTO.getAmount());
        pay.setSupplierAccountRef(reglementDTO.getSupplierAccountRef());
        pay.setVisa(reglementDTO.getVisa());
        pay.setObject(facture.getTypeInvoice());
        pay.setFacture(facture);
        facture.getReglement().add(pay);
        facture.setLastReceiptCost(pay.getAmount());
        double am = facture.getTotalAmount();
        facture.setTotalAmount(am + facture.getLastReceiptCost());
        facture.setRemainingAmount(facture.getCommande().getTotalTAxe() - facture.getTotalAmount());
        accountSupplier.setAmount(pay.getAmount());
        accountCustomer.setAmount(pay.getAmount());
        double bal = accountSupplier.getBalance();
        double bal1 = accountCustomer.getBalance();
        bal+= pay.getAmount();
        bal1-= accountCustomer.getAmount();
        accountCustomer.setBalance(bal1);
        accountSupplier.setBalance(bal);
        if (facture.getTotalAmount() == facture.getCommande().getTotalTAxe()){
            facture.setValidationDate(LocalDate.now());
            pay.setStatut(CONFIRMED);
            facture.setStatut(PAY);
            accountCustomer.setTransactionType(CREDIT);
            accountSupplier.setTransactionType(DEBIT);
            accountCustomer.getPersonalAccount().setInitialBalance(facture.getTotalAmount());
        }else{
            pay.setStatut(Statut.UNFINISHED);
            facture.setStatut(Statut.UNFINISHED);
            accountCustomer.setTransactionType(NP);
            accountSupplier.setTransactionType(NP);
        }

        return reglementRepository.save(pay);
    }

    @Override
    public Reglement update(ReglementDTO reglementDTO) {

        Reglement pay = new Reglement();
        pay.setId(reglementDTO.getId());
        pay.setAmount(reglementDTO.getAmount());
        pay.setSupplierAccountRef(reglementDTO.getSupplierAccountRef());
        pay.setVisa(reglementDTO.getVisa());
        pay.setObject(reglementDTO.getObject());
        Facture facture = factureRepository.findById(reglementDTO.getFacture()).orElseThrow(EntityNotFoundException::new);
        pay.setFacture(facture);
        facture.getReglement().add(pay);
        facture.setLastReceiptCost(pay.getAmount());
        double am = facture.getTotalAmount();
        facture.setTotalAmount(am + facture.getLastReceiptCost());
        facture.setRemainingAmount(facture.getCommande().getTotalTAxe() - facture.getTotalAmount());
        if (facture.getTotalAmount() >= facture.getCommande().getTotalTAxe()){
            facture.setValidationDate(LocalDate.now());
            pay.setStatut(CONFIRMED);
            facture.setStatut(PAY);
        }
        return reglementRepository.save(pay);
    }

    @Override
    public Optional<Reglement> confirmPayment(int id) {

        Reglement pay = reglementRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Payment not found"));

        if (pay.getAmount() != 0){
            pay.setStatut(CONFIRMED);
        }else {
            pay.setStatut(Statut.FAILED);
        }
        reglementRepository.save(pay);

        return reglementRepository.findById(id);
    }

    @Override
    public void delete(int inId,int payId) {

        Facture invoice = factureRepository.findById(inId).orElseThrow(EntityNotFoundException::new);
        Reglement payment = reglementRepository.findById(payId).orElseThrow(EntityNotFoundException::new);
        // Réduire le montant du paiement supprimé de la valeur actuelle de TotalAmount
        double amountToRemove = payment.getAmount();
        double newTotalAmount = invoice.getTotalAmount() - amountToRemove;

        // Mettre à jour TotalAmount avec la nouvelle valeur calculée
        invoice.setTotalAmount(newTotalAmount);

        // Calculer la différence entre le montant total de la commande et le nouveau montant total de la facture
        double remainingAmount = invoice.getCommande().getTotalTAxe() - newTotalAmount;

        // Mettre à jour RemainingAmount avec la nouvelle différence calculée
        invoice.setRemainingAmount(remainingAmount);

        // Supprimer le paiement
        reglementRepository.delete(payment);
    }

    @Override
    public List<Reglement> findAll() {
        return reglementRepository.findAll();
    }

    @Override
    public Optional<Reglement> getPayment(int id) {return reglementRepository.findById(id);}

    @Override
    public String printPdf(HttpServletResponse response, List<Reglement> reglement) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);

        float col = 555f;
        float column[] = {col};
        Table table = new Table(column);

        table.setBackgroundColor(Color.DARK_GRAY).setFontColor(Color.WHITE);
        table.setMarginLeft(10f);
        table.setMarginRight(10f);
        table.addCell(new Cell().add(new Cell().add("LISTE DES REGLEMENTS")
                        .setBold()).setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{70f, 90f, 100f, 90f, 110f, 100f});


        tables.addCell(new Cell().add("ID").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("OBJECT").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("AMOUNT").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("VISA").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));

//
//        for (Payment pay: payment){
//            tables.addCell(new Cell().add(mag.getStr_code()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(mag.getStr_nom()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(mag.getStr_manager()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(mag.getStr_location()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(String.valueOf(mag.getStr_datecreation())).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(String.valueOf(mag.getStr_lastupdate())).setTextAlignment(TextAlignment.CENTER));
//        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }


}
