package com.jas.erp.commande.Service.Implements;

import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.jas.erp.commande.DTO.LivraisonDTO;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Models.Livraison;
import com.jas.erp.commande.Models.LivraisonDetails;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Repository.LivraisonDetailsRepository;
import com.jas.erp.commande.Repository.LivraisonRepository;
import com.jas.erp.commande.Service.LivraisonService;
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


import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;


@RequiredArgsConstructor
@Service
public class LivraisonImpl implements LivraisonService {

    private final LivraisonRepository livraisonRepository;
    private final LivraisonDetailsRepository livraisonDetailsRepository;
    private final CommandeRepository commandeRepository;

    @Override
    public Livraison create(LivraisonDTO livraisonDTO) {

        Livraison del = new Livraison();

        del.setDel_order(livraisonDTO.getDel_order());
        del.setDel_refrence(generateDeliveryNumber());
        del.setDel_supplier(livraisonDTO.getDel_supplier());
        del.setDel_deliverydate(livraisonDTO.getDel_deliverydate());

        Commande ord =  commandeRepository.findById(livraisonDTO.getOrder()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);


        return livraisonRepository.save(del);
    }

    @Override
    public Livraison update(LivraisonDTO livraisonDTO) {

        Livraison del = new Livraison();

        del.setDel_id(livraisonDTO.getDel_id());
        del.setDel_order(livraisonDTO.getDel_order());
        del.setDel_refrence(livraisonDTO.getDel_refrence());
        del.setDel_supplier(livraisonDTO.getDel_supplier());
        del.setDel_deliverydate(livraisonDTO.getDel_deliverydate());

        Commande ord =  commandeRepository.findById(livraisonDTO.getOrder()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);

        return livraisonRepository.save(del);
    }

    @Override
    public void delete(int id) {
        livraisonRepository.deleteById(id);
    }

    @Override
    public List<Livraison> findAll() {
        return livraisonRepository.findAll();
    }

    @Override
    public String printpdf(HttpServletResponse response, int id) throws IOException {

        java.util.Date date = new java.util.Date();

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");

        String month = sdf.format(date);

        Livraison liv = livraisonRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("delivery not found"));

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);


        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {col1};
        float colm[]={col2*3};

        Table table = new Table(column);

        table.addCell(new Cell().add("DELIVERY NOTE").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f));

        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Delivery N°").setBorder(Border.NO_BORDER).setPaddingLeft(25f).setBold());
        tables.addCell(new Cell().add("Date").setBorder(Border.NO_BORDER).setPaddingLeft(230f).setBold());

        tables.addCell(new Cell().add(liv.getDel_refrence()).setBorder(Border.NO_BORDER).setPaddingLeft(35f));
        tables.addCell(new Cell().add(month).setBorder(Border.NO_BORDER).setPaddingLeft(210f));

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

        Paragraph infos = new Paragraph("Nous vous remercions de votre confiance.En accord avec votre Commande, Veuillez trouver les articles suivants:").setFontSize(11f);

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");

        float Infocol[]={140,140,140,140};
        Table threecol = new Table(Infocol);

        threecol.addCell(new Cell().add("Reference").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Designation").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Quantity").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Prix").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));

        for (CommandeDetails comd : liv.getCommande().getCommandedetails()){
            threecol.addCell(new Cell().add(comd.getOod_productreference()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(comd.getOod_productdesignation()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(comd.getOod_quantity())).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(comd.getOod_unitprice())).setTextAlignment(TextAlignment.CENTER));
        }

        float visa[]={250,250};
        Table visacli = new Table(visa);
        visacli.addCell(new Cell(0,4).add("Visa client").setBold()
                .setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setFontSize(12.5f));
        visacli.addCell(new Cell().add("Recu le:").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        visacli.addCell(new Cell().add("Signature:").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());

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
        document.add(infos);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.add(threecol);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(new Paragraph("\n"));
        document.add(visacli);
        document.add(new Paragraph("\n"));
        document.add(new Paragraph("\n"));
        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
        document.close();
        return "edition faite avec succes";
    }

    private String generateDeliveryNumber() {
        long randomId = 0;
        Random rand = new Random();
        randomId = rand.nextLong()/10000000;
        randomId=randomId/100000;
        if(randomId<0) {randomId=-randomId;}

        return "DEL-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+ "-" +randomId;
    }
}
