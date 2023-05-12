package com.jas.erp.commande.Service.Implements;

import com.jas.erp.commande.DTO.LivraisonDetailsDTO;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Models.Livraison;
import com.jas.erp.commande.Models.LivraisonDetails;
import com.jas.erp.commande.Repository.LivraisonDetailsRepository;
import com.jas.erp.commande.Repository.LivraisonRepository;
import com.jas.erp.commande.Service.LivraisonDetailsService;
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


import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@RequiredArgsConstructor
@Service
public class LivraisonDetailsImpl implements LivraisonDetailsService {
    private final LivraisonDetailsRepository livraisonDetailsRepository;
    private  final ProductRepo productRepo;
    private final LivraisonRepository livraisonRepository;

    @Override
    public LivraisonDetails create(LivraisonDetailsDTO livraisonDetailsDTO) {

        LivraisonDetails ld = new LivraisonDetails();

        Livraison livraison = livraisonRepository.findById(livraisonDetailsDTO.getLivraison()).orElseThrow(EntityNotFoundException::new);
        Product product = productRepo.findById(livraisonDetailsDTO.getProd()).orElseThrow(EntityNotFoundException::new);

            ld.setDld_productdesignation(product.getDesignation());
            ld.setDld_productreference(product.getReference());
            for (CommandeDetails cmd : livraison.getCommande().getCommandedetails()){
                if (livraisonDetailsDTO.getProd() == cmd.getProduct().getPro_id()){
                    ld.setDld_quantityorder(cmd.getOod_quantity());
                }
            }
            ld.setDld_quantitysupply(livraisonDetailsDTO.getDld_quantitysupply());
            ld.setDld_quantityremain(ld.getDld_quantityorder() - ld.getDld_quantitysupply());
//            ld.setDld_unitorder(livraisonDetailsDTO.getDld_unitorder());
//            ld.setDld_unitsupply(livraisonDetailsDTO.getDld_unitsupply());
            ld.setLivraison(livraison);
            ld.setProduct(product);
        return livraisonDetailsRepository.save(ld);
    }

    @Override
    public LivraisonDetails update(LivraisonDetailsDTO livraisonDetailsDTO,int id,int ide) {


        LivraisonDetails ld = livraisonDetailsRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        Livraison livraison = livraisonRepository.findById(ide).orElseThrow(EntityNotFoundException::new);
        Product product = productRepo.findById(livraisonDetailsDTO.getProd()).orElseThrow(EntityNotFoundException::new);
        ld.setDld_productdesignation(product.getDesignation());
        ld.setDld_productreference(product.getReference());
        for (CommandeDetails cmd : livraison.getCommande().getCommandedetails()){
            if (livraisonDetailsDTO.getProd() == cmd.getProduct().getPro_id()){
                ld.setDld_quantityorder(cmd.getOod_quantity());
            }
        }
        ld.setDld_quantitysupply(livraisonDetailsDTO.getDld_quantitysupply());
        ld.setDld_quantityremain(ld.getDld_quantityorder() - ld.getDld_quantitysupply());
//            ld.setDld_unitorder(livraisonDetailsDTO.getDld_unitorder());
//            ld.setDld_unitsupply(livraisonDetailsDTO.getDld_unitsupply());
        ld.setLivraison(livraison);
        ld.setProduct(product);
        return livraisonDetailsRepository.save(ld);
    }

    @Override
    public void delete(int id) {
        livraisonDetailsRepository.deleteById(id);}

    @Override
    public List<LivraisonDetails> findAll() {return livraisonDetailsRepository.findAll();}

    @Override
    public String printpdf(HttpServletResponse response, List<LivraisonDetails> Lld) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);

        float col = 555f;
        float column[] = {col};
        Table table = new Table(column);

        table.setBackgroundColor(Color.DARK_GRAY).setFontColor(Color.WHITE);
        table.setMarginLeft(10f);
        table.setMarginRight(10f);
        table.addCell(new Cell().add(new Cell().add("DETAILS LIVRAISON").setBold())
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{100f, 90f, 70f, 70f, 70f, 95f,95f});

        tables.addCell(new Cell().add("DESIGNATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("ORDER").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("SUPPLY").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("REMAIN").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("UnitOrder").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("UnitSupply").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));


        for (LivraisonDetails ld: Lld){
            tables.addCell(new Cell().add(ld.getDld_productdesignation()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(ld.getDld_productreference())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(ld.getDld_quantityorder())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(ld.getDld_quantitysupply())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(ld.getDld_quantityremain())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(ld.getDld_unitorder()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(ld.getDld_unitsupply()).setTextAlignment(TextAlignment.CENTER));
        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }
}
