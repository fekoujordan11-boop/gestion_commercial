package com.gestion_commerciale.gestion_commande.Service.Implements;

import com.gestion_commerciale.gestion_commande.DTO.LivraisonDTO;
import com.gestion_commerciale.gestion_commande.Models.Commande;
import com.gestion_commerciale.gestion_commande.Models.Livraison;
import com.gestion_commerciale.gestion_commande.Models.LivraisonDetails;
import com.gestion_commerciale.gestion_commande.Repository.CommandeRepository;
import com.gestion_commerciale.gestion_commande.Repository.LivraisonDetailsRepository;
import com.gestion_commerciale.gestion_commande.Repository.LivraisonRepository;
import com.gestion_commerciale.gestion_commande.Service.LivraisonService;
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
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@AllArgsConstructor
@Service
public class LivraisonImpl implements LivraisonService {

    private final LivraisonRepository livraisonRepository;
    private final LivraisonDetailsRepository livraisonDetailsRepository;
    private final CommandeRepository commandeRepository;

    @Override
    public Livraison create(LivraisonDTO livraisonDTO) {

        Livraison del = new Livraison();

        del.setDel_order(livraisonDTO.getDel_order());
        del.setDel_refrence(livraisonDTO.getDel_refrence());
        del.setDel_supplier(livraisonDTO.getDel_supplier());
        del.setDel_deliverydate(livraisonDTO.getDel_deliverydate());

        Commande ord =  commandeRepository.findById(livraisonDTO.getDeliveryDetails()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);
        LivraisonDetails ddl = livraisonDetailsRepository.findById(livraisonDTO.getDeliveryDetails()).orElseThrow(EntityNotFoundException::new);
        del.setLivraisonDetails(ddl);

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

        Commande ord =  commandeRepository.findById(livraisonDTO.getDeliveryDetails()).orElseThrow(EntityNotFoundException::new);
        del.setCommande(ord);
        LivraisonDetails ddl = livraisonDetailsRepository.findById(livraisonDTO.getDeliveryDetails()).orElseThrow(EntityNotFoundException::new);
        del.setLivraisonDetails(ddl);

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
    public String printpdf(HttpServletResponse response) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);

        float col = 555f;
        float column[] = {col};
        Table table = new Table(column);

        table.setBackgroundColor(Color.DARK_GRAY).setFontColor(Color.WHITE);
        table.setMarginLeft(10f);
        table.setMarginRight(10f);
        table.addCell(new Cell().add(new Cell().add("LISTE DES LIVRAISONS").setBold())
                        .setTextAlignment(TextAlignment.CENTER)
                        .setVerticalAlignment(VerticalAlignment.MIDDLE)
                        .setMarginTop(50f)
                        .setPaddingTop(20f)
                        .setMarginBottom(50f)
                        .setPaddingBottom(20f)
                        .setFontSize(30f)
                        .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{70f, 90f, 100f, 100f, 100f, 95f});

        tables.addCell(new Cell().add("ORDER").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("SUPPLIER").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DESIGNATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("QUANTITE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));

//        List<ResultPrintsec> reprisec = sectionRepository.findbysection();
//
//        for (ResultPrintsec rps: reprisec){
//            tables.addCell(new Cell().add(rps.getSec_code()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(rps.getSec_manager()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(rps.getStr_nom()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(rps.getSec_description()).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(String.valueOf(rps.getSec_creationdate())).setTextAlignment(TextAlignment.CENTER));
//            tables.addCell(new Cell().add(String.valueOf(rps.getSec_lastupdate())).setTextAlignment(TextAlignment.CENTER));
//        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }
}
