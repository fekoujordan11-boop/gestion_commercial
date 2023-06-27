package com.jas.erp.commande.Service.Implements;


import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.HorizontalAlignment;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.VerticalAlignment;
import com.jas.erp.PersonnalAccount.Model.AccountDetails;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Repository.AccountDetailsRepo;
import com.jas.erp.PersonnalAccount.Repository.PersonalAccountRepo;
import com.jas.erp.commande.DTO.FactureDTO;
import com.jas.erp.commande.Enums.Statut;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.*;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Repository.FactureRepository;
import com.jas.erp.commande.Service.FactureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;

import static com.jas.erp.PersonnalAccount.Enum.TransactionType.NP;


@RequiredArgsConstructor
@Service
public class FactureImpl implements FactureService {

    private final FactureRepository factureRepository;
    private final CommandeRepository commandeRepository;
    private final AccountDetailsRepo detailsRepo;
    private final PersonalAccountRepo personalAccountRepo;


    @Override
    public Facture create(FactureDTO factureDTO,long custId,long supId) {
        Facture facture = new Facture();

        Commande commande = commandeRepository.findById(factureDTO.getCommande()).orElseThrow(EntityNotFoundException::new);
        facture.setCommande(commande);
        PersonalAccount personalCust = personalAccountRepo.findById(custId).orElseThrow(EntityNotFoundException::new);
        PersonalAccount personalSup =  personalAccountRepo.findById(supId).orElseThrow(EntityNotFoundException::new);

        facture.setTypeInvoice(String.valueOf(commande.getTypeOrder()));
        facture.setCustomerRef(commande.getCustomer().getMoral_person().getRaisonSocial());
        facture.setTypeOrder(String.valueOf(commande.getTypeOrder()));
        facture.setReference(generateInvoiceNumber());
        facture.setSupplierRef(commande.getSupplier().getMoral_person().getRaisonSocial());
        facture.setValidationDate(LocalDate.now().plusDays(30));
        facture.setStatut(Statut.ON_HOLD);
        facture.setTotalAmountLetter(commande.getTotalAmountLetter());
        facture.setPaymentDeadline(LocalDate.now().plusDays(30));
        facture.setPreTAxtTotal(commande.getPreTAxAmount());

        AccountDetails custAccount = new AccountDetails();
        custAccount.setPersonalAccount(personalCust);
        custAccount.setAmount(commande.getTotalTAxe());
        custAccount.setInvoiceNumber(facture.getReference());
        custAccount.setTransactionType(NP);
        detailsRepo.save(custAccount);
        AccountDetails supAccount = new AccountDetails();
        supAccount.setPersonalAccount(personalSup);
        supAccount.setAmount(commande.getTotalTAxe());
        supAccount.setInvoiceNumber(facture.getReference());
        supAccount.setTransactionType(NP);
        detailsRepo.save(supAccount);
        return factureRepository.save(facture);
    }

    @Override
    public List<Facture> findAll() {
        return factureRepository.findAll();
    }

    @Override
    public Optional<Facture> getInvoice(int id) {
        return factureRepository.findById(id);
    }
    @Override
    public String printPdf(HttpServletResponse response, int id) throws IOException {

        PdfWriter typewriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(typewriter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        Facture facture = factureRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invoice not found"));

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {100f,col1};
        float colm[]={col2*3};

        String imgpth = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgdata = ImageDataFactory.create(imgpth);
        Image img = new Image(imgdata);

        String imgpath = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgdatas = ImageDataFactory.create(imgpath);
        Image image = new Image(imgdatas);

        float x = pdfDocument.getDefaultPageSize().getWidth()/2-115;
        float y = pdfDocument.getDefaultPageSize().getHeight()/2-105;
        image.setFixedPosition(x,y);
        image.setOpacity(0.3f);

        Table table = new Table(column);
        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add("SUPPLIER INVOICE").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));

        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Invoice N°").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(facture.getReference()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add("Invoice Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBold());
        tables.addCell(new Cell().add(String.valueOf(facture.getRegisteredDate())).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add("N° Commande").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(facture.getCommande().getReference()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));

        Table divides= new Table(colm);
        Border borde = new DashedBorder(Color.GRAY,0.5f);

        float Infos[]={120,120,150,200};
        Table bilshi = new Table(Infos);

        bilshi.addCell(new Cell(0,4).add("Shipping/Billing Information").setBold()
                .setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setFontSize(12.5f));

        bilshi.addCell(new Cell().add("Name supplier").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Reference").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());

        bilshi.addCell(new Cell().add("Name Customer").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Date pour livraison").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");

        float Infocol[]={170,100,100,100,100,100,100,100};
        Table threecol = new Table(Infocol);

        threecol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Quantity").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Unite").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Prix.U").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("HT").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("IR(%)").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("TVA(%)").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("TTC").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.UK);
        for (CommandeDetails commandeDetails : facture.getCommande().getCommandeDetails()){
            threecol.addCell(new Cell().add(commandeDetails.getProductDesignation()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getQuantity()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(commandeDetails.getProduct().getUnit().getSymbol()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getUnitPrice()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getPretaxTotal()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getIncomeTAxe()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getValueAddTAxe()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getTotalPrice()))).setTextAlignment(TextAlignment.CENTER));
        }

        float bilan[] = {110,110};
        Table bil = new Table(bilan);
        bil.setHorizontalAlignment(HorizontalAlignment.RIGHT);
        bil.setMarginTop(4f);
        bil.addCell(new Cell().add("Hors Taxe").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(facture.getCommande().getPreTAxAmount()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Total IR").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(facture.getCommande().getTotalIncome()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("TVA").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(facture.getCommande().getTotalAddTAxe()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Net à payer").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(facture.getCommande().getTotalTAxe()))).setTextAlignment(TextAlignment.CENTER));


        float wordLetter[]={300,300};
        Table letter = new Table(wordLetter);
        letter.addCell(new Cell().add("Arrêtée la presente facture a la somme de:").setBorder(Border.NO_BORDER).setBold().setUnderline());
        letter.addCell(new Cell().add(facture.getTotalAmountLetter()).setBorder(Border.NO_BORDER).setItalic());

        Paragraph merci = new Paragraph("****** Nous vous remercions de votre confiance ******").setTextAlignment(TextAlignment.CENTER).setBold();

        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(divider);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.add(new Paragraph("\n"));
        document.add(divides.setBorder(borde));
        document.add(new Paragraph("\n"));
        document.add(bilshi);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.add(image);
        document.add(threecol);
        document.add(bil);
        document.add(new Paragraph("\n"));
        document.add(letter);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(new Paragraph("\n"));
        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
        document.add(merci);
        document.close();
        return "edition faite avec succes";
    }

    private String generateInvoiceNumber() {
        int lastId ;
        if (factureRepository.lastId() == null) {
            lastId = 1;
        } else {
            lastId = factureRepository.lastId()+1;
        }
        String reference = String.format("%05d", lastId);
        return "INV-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }

}
