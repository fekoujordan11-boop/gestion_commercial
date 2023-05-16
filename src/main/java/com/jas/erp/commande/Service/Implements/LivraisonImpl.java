package com.jas.erp.commande.Service.Implements;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Image;
import com.jas.erp.commande.DTO.LivraisonDTO;
import com.jas.erp.commande.DTO.LivraisonDetailsDTO;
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
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.VerticalAlignment;


import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.*;


@RequiredArgsConstructor
@Service
public class LivraisonImpl implements LivraisonService {

    private final LivraisonRepository livraisonRepository;
    private  final ProductRepo productRepo;
    private final CommandeRepository commandeRepository;

    @Override
    public Livraison create(LivraisonDTO livraisonDTO) {
        Livraison del = new Livraison();
        Commande ord =  commandeRepository.findById(livraisonDTO.getOrder()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);
        del.setDel_order(ord.getOrd_typeorder());
        del.setDel_refrence(generateDeliveryNumber());
        del.setDel_supplier(livraisonDTO.getDel_supplier());
        del.setDel_deliverydate(livraisonDTO.getDel_deliverydate());

            List<LivraisonDetails> livraisonDetails = new ArrayList<>();
            for (LivraisonDetailsDTO cmd : livraisonDTO.getLivraisonDetails()){
                LivraisonDetails lide = new LivraisonDetails();
                Product product = productRepo.findById(cmd.getProd()).orElseThrow(EntityNotFoundException::new);
                lide.setDld_productdesignation(product.getDesignation());
                lide.setDld_productreference(product.getReference());
                for (CommandeDetails com : ord.getCommandedetails()){
                    if (cmd.getProd() == com.getProduct().getPro_id()){
                        lide.setDld_quantityorder(com.getOod_quantity());
                    }
                }
                lide.setDld_quantitysupply(cmd.getDld_quantitysupply());
                lide.setDld_quantityremain(lide.getDld_quantityorder() - lide.getDld_quantitysupply());
                lide.setLivraison(del);
                lide.setProduct(product);
                livraisonDetails.add(lide);
            }
        del.setLivraisonDetails(livraisonDetails);
        return livraisonRepository.save(del);
    }

    @Override
    public Livraison update(LivraisonDTO livraisonDTO) {
        Livraison del = new Livraison();
        del.setDel_id(livraisonDTO.getDel_id());
        Commande ord =  commandeRepository.findById(livraisonDTO.getOrder()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);
        del.setDel_order(ord.getOrd_typeorder());
        del.setDel_refrence(generateDeliveryNumber());
        del.setDel_supplier(livraisonDTO.getDel_supplier());
        del.setDel_deliverydate(livraisonDTO.getDel_deliverydate());

        List<LivraisonDetails> livraisonDetails = new ArrayList<>();

        double qti=0,sup=0,rest=0; String prod, ref;
        for (CommandeDetails comd : ord.getCommandedetails()){
            prod = comd.getOod_productdesignation();
            ref = comd.getOod_productreference();
            qti = comd.getOod_quantity();

            LivraisonDetails lide = new LivraisonDetails();
            lide.setDld_productdesignation(prod);
            lide.setDld_productreference(ref);
            lide.setDld_quantityorder(qti);
            for (LivraisonDetailsDTO cmd : livraisonDTO.getLivraisonDetails()) {
                System.out.println(cmd.getProd());
                System.out.println(comd.getProduct().getPro_id());
                if(cmd.getProd() == comd.getProduct().getPro_id()){
                    lide.setDld_id(cmd.getDld_id());
                    Product product = productRepo.findById(cmd.getProd()).orElseThrow(EntityNotFoundException::new);
                    sup = cmd.getDld_quantitysupply();
                    rest = qti - sup;
                    lide.setProduct(product);
                }
            }
            lide.setDld_quantitysupply(sup);
            lide.setDld_quantityremain(rest);
            lide.setLivraison(del);
            livraisonDetails.add(lide);
//             lide.setDld_unitorder(lide.getDld_unitorder());
//              lide.setDld_unitsupply(lide.getDld_unitsupply());

        }
        del.setLivraisonDetails(livraisonDetails);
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
        float column[] = {100f,col1};
        float colm[]={col2*3};

        String imgpth = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgdata = ImageDataFactory.create(imgpth);
        Image img = new Image(imgdata);


        String imgpath = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgdatas = ImageDataFactory.create(imgpath);
        Image image = new Image(imgdatas);

        float x = pdfDocument.getDefaultPageSize().getWidth()/2-115;
        float y = pdfDocument.getDefaultPageSize().getHeight()/2-200;
        image.setFixedPosition(x,y);
        image.setOpacity(0.3f);

        Table table = new Table(column);
        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add("DELIVERY NOTE").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));

        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Delivery N°").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(liv.getDel_refrence()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add("Date").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(month).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add("N° Commande").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(liv.getCommande().getOrd_reference()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));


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

        float Infocol[]={100,170,100,100,100,100};
        Table threecol = new Table(Infocol);

        threecol.addCell(new Cell().add("Reference").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Designation").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Unite").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Qte com").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Qte Recu").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("restant").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.UK);
        for (LivraisonDetails lide : liv.getLivraisonDetails()){
            threecol.addCell(new Cell().add(lide.getProduct().getReference()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(lide.getProduct().getDesignation()).setTextAlignment(TextAlignment.CENTER));
                for (CommandeDetails comd : liv.getCommande().getCommandedetails()){
                    if (lide.getProduct().getPro_id() == comd.getProduct().getPro_id()){
                        threecol.addCell(new Cell().add(comd.getProduct().getUnit().getSymbol()).setTextAlignment(TextAlignment.CENTER));
                        threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(comd.getOod_quantity()))).setTextAlignment(TextAlignment.CENTER));
                    }
                }
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(lide.getDld_quantitysupply()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(lide.getDld_quantityremain()))).setTextAlignment(TextAlignment.CENTER));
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
        document.add(image);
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
        int last = livraisonRepository.lastId() + 1;
        String reference = String.format("%05d", last);
        return "DEL-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }
}
