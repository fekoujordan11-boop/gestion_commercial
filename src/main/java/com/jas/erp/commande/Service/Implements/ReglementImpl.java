package com.jas.erp.commande.Service.Implements;

import com.jas.erp.commande.DTO.ReglementDTO;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Facture;
import com.jas.erp.commande.Models.Reglement;
import com.jas.erp.commande.Models.Statut;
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

@RequiredArgsConstructor
@Service
public class ReglementImpl implements ReglementService {
    private  final ReglementRepository reglementRepository;
    private final FactureRepository factureRepository;

    @Override
    public Reglement create(ReglementDTO reglementDTO) {

        Reglement pay = new Reglement();

        pay.setPay_amount(reglementDTO.getPay_amount());
        pay.setPay_SupplierAccountRef(reglementDTO.getPay_supplierAccountRef());
        pay.setPay_visa(reglementDTO.getPay_visa());
        pay.setPay_object(reglementDTO.getPay_object());
        Facture facture = factureRepository.findById(reglementDTO.getFacture()).orElseThrow(EntityNotFoundException::new);
        pay.setFacture(facture);
        facture.getReglement().add(pay);
        facture.setInv_LastReceiptCost(pay.getPay_amount());
        double am = facture.getInv_TotalAmount();
        facture.setInv_TotalAmount(am + facture.getInv_LastReceiptCost());
        facture.setInv_RemainingAmount(facture.getCommande().getOrd_TotalTAxe() - facture.getInv_TotalAmount());
        if (facture.getInv_TotalAmount() >= facture.getCommande().getOrd_TotalTAxe()){
            facture.setInv_ValidationDate(LocalDate.now());
            pay.setStatut(Statut.CONFIRMED);
            facture.setStatut(Statut.PAY);
        }else{
            pay.setStatut(Statut.UNFINISHED);
            facture.setStatut(Statut.UNFINISHED);
        }
        return reglementRepository.save(pay);
    }

    @Override
    public Reglement update(ReglementDTO reglementDTO) {

        Reglement pay = new Reglement();
        pay.setPay_id(reglementDTO.getPay_id());
        pay.setPay_amount(reglementDTO.getPay_amount());
        pay.setPay_SupplierAccountRef(reglementDTO.getPay_supplierAccountRef());
        pay.setPay_visa(reglementDTO.getPay_visa());
        pay.setPay_object(reglementDTO.getPay_object());
        Facture facture = factureRepository.findById(reglementDTO.getFacture()).orElseThrow(EntityNotFoundException::new);
        pay.setFacture(facture);
        facture.getReglement().add(pay);
        facture.setInv_LastReceiptCost(pay.getPay_amount());
        double am = facture.getInv_TotalAmount();
        facture.setInv_TotalAmount(am + facture.getInv_LastReceiptCost());
        facture.setInv_RemainingAmount(facture.getCommande().getOrd_TotalTAxe() - facture.getInv_TotalAmount());
        if (facture.getInv_TotalAmount() >= facture.getCommande().getOrd_TotalTAxe()){
            facture.setInv_ValidationDate(LocalDate.now());
            pay.setStatut(Statut.CONFIRMED);
            facture.setStatut(Statut.PAY);
        }
        return reglementRepository.save(pay);
    }

    @Override
    public Optional<Reglement> confirmpayment(int id) {

        Reglement pay = reglementRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Payment not found"));

        if (pay.getPay_amount() != 0){
            pay.setStatut(Statut.CONFIRMED);
        }else {
            pay.setStatut(Statut.FAILED);
        }
        reglementRepository.save(pay);

        return reglementRepository.findById(id);
    }

    @Override
    public List<Reglement> findAll() {
        return reglementRepository.findAll();
    }

    @Override
    public Optional<Reglement> getpayment(int id) {return reglementRepository.findById(id);}

    @Override
    public String printpdf(HttpServletResponse response, List<Reglement> reglement) throws IOException {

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
