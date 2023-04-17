package com.jas.erp.commande.Service.Implements;


import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.jas.erp.commande.DTO.FactureDTO;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Models.Facture;
import com.jas.erp.commande.Models.Reglement;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Repository.FactureRepository;
import com.jas.erp.commande.Service.FactureService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;


@RequiredArgsConstructor
@Service
public class FactureImpl implements FactureService {

    private final FactureRepository factureRepository;
    private final CommandeRepository commandeRepository;

    @Override
    public Facture create(FactureDTO factureDTO) {
        Facture facture = new Facture();

        Commande commande = commandeRepository.findById(factureDTO.getCommande()).orElseThrow(EntityNotFoundException::new);
        facture.setCommande(commande);

        List<Reglement> paie = new ArrayList<>();

        facture.setInv_typeinvoice(factureDTO.getInv_typeinvoice());
        facture.setInv_customerref(factureDTO.getInv_customerref());
        facture.setInv_reference(generateInvoiceNumber());
        facture.setInv_typeorder(factureDTO.getInv_typeorder());
        facture.setInv_supplierref(factureDTO.getInv_supplierref());
        facture.setInv_totalamount(Double.valueOf(0));

        facture.setInv_validationdate(LocalDate.now().plusDays(30));

        for (Reglement paies : paie){
            if (paies.getPay_amount() < commande.getOrd_totaltaxe()){
                facture.setInv_advanceamount(paies.getPay_amount());
                facture.setInv_remainingamount(commande.getOrd_totaltaxe() - facture.getInv_advanceamount());
                facture.setInv_lastreceiptcost(facture.getInv_advanceamount());
                facture.setInv_totalamount(facture.getInv_advanceamount());
            }
            if (paies.getPay_amount() == commande.getOrd_totaltaxe()){
                facture.setInv_validationdate(LocalDate.now());
                facture.setInv_totalamount(paies.getPay_amount());
            }

        }

        facture.setInv_totalamountletter(commande.getOrd_totalamountletter());
        facture.setInv_paymentdeadline(LocalDate.now().plusDays(30));
        facture.setInv_pretaxttotal(commande.getOrd_pretaxamount());
        facture.setInv_discountrates(commande.getOrd_discountrates());
        facture.setInv_discountamount(commande.getOrd_totaldiscount());

        return factureRepository.save(facture);
    }

    @Override
    public Facture update(FactureDTO factureDTO) {
        Facture facture = new Facture();
        facture.setInv_id(factureDTO.getInv_id());
        Commande commande = commandeRepository.findById(factureDTO.getCommande()).orElseThrow(EntityNotFoundException::new);
        facture.setCommande(commande);

        List<Reglement> paie = new ArrayList<>();

        facture.setInv_typeinvoice(factureDTO.getInv_typeinvoice());
        facture.setInv_customerref(factureDTO.getInv_customerref());
        facture.setInv_reference(generateInvoiceNumber());
        facture.setInv_typeorder(factureDTO.getInv_typeorder());
        facture.setInv_supplierref(factureDTO.getInv_supplierref());
        facture.setInv_totalamount(Double.valueOf(0));

        facture.setInv_validationdate(LocalDate.now().plusDays(30));

        for (Reglement paies : paie){
            if (paies.getPay_amount() < commande.getOrd_totaltaxe()){
                facture.setInv_advanceamount(paies.getPay_amount());
                facture.setInv_remainingamount(commande.getOrd_totaltaxe() - facture.getInv_advanceamount());
                facture.setInv_lastreceiptcost(facture.getInv_advanceamount());
                facture.setInv_totalamount(facture.getInv_advanceamount());
            }
            if (paies.getPay_amount() == commande.getOrd_totaltaxe()){
                facture.setInv_validationdate(LocalDate.now());
                facture.setInv_totalamount(paies.getPay_amount());
            }

        }

        facture.setInv_totalamountletter(commande.getOrd_totalamountletter());
        facture.setInv_paymentdeadline(LocalDate.now().plusDays(30));
        facture.setInv_pretaxttotal(commande.getOrd_pretaxamount());
        facture.setInv_discountrates(commande.getOrd_discountrates());
        facture.setInv_discountamount(commande.getOrd_totaldiscount());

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
    public String printpdf(HttpServletResponse response, int id) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);


        Facture facture = factureRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invoice not found"));

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {col1};
        float colm[]={col2*3};

        Table table = new Table(column);

        table.addCell(new Cell().add("INVOICE").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f));

        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Invoice N°").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
        tables.addCell(new Cell().add("Invoice Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());

        tables.addCell(new Cell().add(facture.getInv_reference()).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(facture.getInv_registereddate())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));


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

        float Infocol[]={140,140,140,140};
        Table threecol = new Table(Infocol);

        threecol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Quantity").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Price").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Total").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));

        for (CommandeDetails commandeDetails : facture.getCommande().getCommandedetails()){
            threecol.addCell(new Cell().add(commandeDetails.getOod_productdesignation()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(commandeDetails.getOod_quantity())).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(commandeDetails.getOod_unitprice())).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(commandeDetails.getOod_pretaxtotal())).setTextAlignment(TextAlignment.CENTER));
        }
        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("Total HT").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add(String.valueOf(facture.getCommande().getOrd_pretaxamount())).setTextAlignment(TextAlignment.CENTER).setFontColor(Color.WHITE).setBackgroundColor(Color.BLACK, 0.7f));

        if (facture.getInv_discountamount() != 0){
            threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
            threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
            threecol.addCell(new Cell().add("Remise").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            threecol.addCell(new Cell().add(String.valueOf(facture.getInv_discountrates()+"%")).setTextAlignment(TextAlignment.CENTER).setFontColor(Color.WHITE).setBackgroundColor(Color.BLACK, 0.7f));
        }

        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("Total TTC").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add(String.valueOf(facture.getCommande().getOrd_totaltaxe())).setTextAlignment(TextAlignment.CENTER).setFontColor(Color.WHITE).setBackgroundColor(Color.BLACK, 0.7f));

        float wordletter[]={300,300};
        Table letter = new Table(wordletter);
        letter.addCell(new Cell().add("Arrêtée la presente facture a la somme de:").setBorder(Border.NO_BORDER));
        letter.addCell(new Cell().add(facture.getInv_totalamountletter()).setBold().setBorder(Border.NO_BORDER));

        Paragraph merci = new Paragraph("****** Nous vous remercions de votre confiance ******").setTextAlignment(TextAlignment.CENTER).setBold();

        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(divider);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.add(divides.setBorder(borde));
        document.add(new Paragraph("\n"));
        document.add(bilshi);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.add(threecol);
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
        long randomId = 0;
        Random rand = new Random();
        randomId = rand.nextLong()/10000000;
        randomId=randomId/100000;

        if(randomId<0) {randomId=-randomId;}

        return "INV-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+ "-" +randomId;
    }
}
