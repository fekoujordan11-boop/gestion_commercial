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
        Commande ord =  commandeRepository.findById(livraisonDTO.getCommande()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);
        del.setOrders(String.valueOf(ord.getTypeOrder()));
        del.setReference(generateDeliveryNumber());
        del.setSupplier(livraisonDTO.getSupplier());
        del.setDeliveryDate(livraisonDTO.getDelivery());

            List<LivraisonDetails> livraisonDetails = new ArrayList<>();
            for (LivraisonDetailsDTO cmd : livraisonDTO.getLivraisonDetails()){
                LivraisonDetails lide = new LivraisonDetails();
                Product product = productRepo.findById(cmd.getProd()).orElseThrow(EntityNotFoundException::new);
                lide.setProductDesignation(product.getDesignation());
                lide.setProductReference(product.getReference());
                for (CommandeDetails com : ord.getCommandeDetails()){
                    if (cmd.getProd() == com.getProduct().getPro_id()){
                        lide.setQuantityOrder(com.getQuantity());
                    }
                }
                lide.setQuantitySupply(cmd.getQuantitatively());
                lide.setQuantityRemain(lide.getQuantityOrder() - lide.getQuantitySupply());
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
        del.setId(livraisonDTO.getId());
        Commande ord =  commandeRepository.findById(livraisonDTO.getCommande()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);
        del.setOrders(String.valueOf(ord.getTypeOrder()));
        del.setReference(generateDeliveryNumber());
        del.setSupplier(livraisonDTO.getSupplier());
        del.setDeliveryDate(livraisonDTO.getDelivery());

        List<LivraisonDetails> livraisonDetails = new ArrayList<>();

        double qti=0,sup=0,rest=0; String prod, ref;
        for (CommandeDetails comd : ord.getCommandeDetails()){
            prod = comd.getProductDesignation();
            ref = comd.getProductReference();
            qti = comd.getQuantity();

            LivraisonDetails lide = new LivraisonDetails();
            lide.setProductDesignation(prod);
            lide.setProductReference(ref);
            lide.setQuantityOrder(qti);
            for (LivraisonDetailsDTO cmd : livraisonDTO.getLivraisonDetails()) {
                System.out.println(cmd.getProd());
                System.out.println(comd.getProduct().getPro_id());
                if(cmd.getProd() == comd.getProduct().getPro_id()){
                    lide.setId(cmd.getId());
                    Product product = productRepo.findById(cmd.getProd()).orElseThrow(EntityNotFoundException::new);
                    sup = cmd.getQuantitatively();
                    rest = qti - sup;
                    lide.setProduct(product);
                }
            }
            lide.setQuantitySupply(sup);
            lide.setQuantityRemain(rest);
            lide.setLivraison(del);
            livraisonDetails.add(lide);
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
    public String printPdf(HttpServletResponse response, int id) throws IOException {

        java.util.Date date = new java.util.Date();

        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");

        String month = sdf.format(date);

        Livraison liv = livraisonRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("delivery not found"));

        PdfWriter typewriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(typewriter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {100f,col1};
        float colm[]={col2*3};

        String imgPath = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgData = ImageDataFactory.create(imgPath);
        Image img = new Image(imgData);

        ImageData imgDates = ImageDataFactory.create(imgPath);
        Image image = new Image(imgDates);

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
        tables.addCell(new Cell().add(liv.getReference()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add("Date").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(month).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add("N° Commande").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER));
        tables.addCell(new Cell().add(liv.getCommande().getReference()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));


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
                for (CommandeDetails comd : liv.getCommande().getCommandeDetails()){
                    if (lide.getProduct().getPro_id() == comd.getProduct().getPro_id()){
                        threecol.addCell(new Cell().add(comd.getProduct().getUnit().getSymbol()).setTextAlignment(TextAlignment.CENTER));
                        threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(comd.getQuantity()))).setTextAlignment(TextAlignment.CENTER));
                    }
                }
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(lide.getQuantitySupply()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(lide.getQuantityRemain()))).setTextAlignment(TextAlignment.CENTER));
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
        int lastId ;
        if (livraisonRepository.lastId() == null){
            lastId = 1;
        } else {
            lastId = livraisonRepository.lastId() + 1;
        }
        String reference = String.format("%05d", lastId);
        return "DEL-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }
}
