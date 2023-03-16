package com.gestion_commerciale.gestion_commande.Service.Implements;

import com.gestion_commerciale.gestion_commande.DTO.CommandeDetailDTO;
import com.gestion_commerciale.gestion_commande.Models.CommandeDetails;
import com.gestion_commerciale.gestion_commande.Repository.CommandeDetailsRepository;
import com.gestion_commerciale.gestion_commande.Service.CommandeDetailsService;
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



import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


@AllArgsConstructor
@Service
public class CommandedetailsImpl implements CommandeDetailsService {

    private  final CommandeDetailsRepository commandeDetailsRepository;

    @Override
    public CommandeDetails create(CommandeDetailDTO commandeDetailDTO) {

        CommandeDetails cmd = new CommandeDetails();

        cmd.setOod_productdesignation(commandeDetailDTO.getOod_productdesignation());
        cmd.setOod_productreference(commandeDetailDTO.getOod_productreference());
        cmd.setOod_reference(commandeDetailDTO.getOod_reference());
        cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
        cmd.setOod_unitprice(commandeDetailDTO.getOod_unitprice());
        float pht = commandeDetailDTO.getOod_quantity() * commandeDetailDTO.getOod_unitprice();
        cmd.setOod_pretaxtotal(pht);
        cmd.setOod_valueaddtaxe(commandeDetailDTO.getOod_valueaddtaxe() / 100);
         float ttc = cmd.getOod_pretaxtotal() * (1 + cmd.getOod_valueaddtaxe());
        cmd.setOod_totalprice(ttc);
        cmd.setOod_discountrate(commandeDetailDTO.getOod_discountrate() / 100);
        if (cmd.getOod_totalprice()>=  100000) {
            float mr = cmd.getOod_totalprice() * cmd.getOod_discountrate();
            cmd.setOod_discountamount(cmd.getOod_totalprice() - mr);
        }else{
            cmd.setOod_discountamount(Float.valueOf(0));
        }
        cmd.setOod_incometaxe(commandeDetailDTO.getOod_incometaxe());


        return commandeDetailsRepository.save(cmd);
    }

    @Override
    public CommandeDetails update(CommandeDetailDTO commandeDetailDTO) {

        CommandeDetails cmd = new CommandeDetails();

        cmd.setOod_id(commandeDetailDTO.getOod_id());
        cmd.setOod_productdesignation(commandeDetailDTO.getOod_productdesignation());
        cmd.setOod_productreference(commandeDetailDTO.getOod_productreference());
        cmd.setOod_reference(commandeDetailDTO.getOod_reference());
        cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
        cmd.setOod_unitprice(commandeDetailDTO.getOod_unitprice());
        float pht = commandeDetailDTO.getOod_quantity() * commandeDetailDTO.getOod_unitprice();
        cmd.setOod_pretaxtotal(pht);
        cmd.setOod_valueaddtaxe(commandeDetailDTO.getOod_valueaddtaxe() / 100);
        float ttc = cmd.getOod_pretaxtotal() * (1 + cmd.getOod_valueaddtaxe());
        cmd.setOod_totalprice(ttc);
        cmd.setOod_discountrate(commandeDetailDTO.getOod_discountrate() / 100);
        if (cmd.getOod_totalprice()>=  100000) {
            float mr = cmd.getOod_totalprice() * cmd.getOod_discountrate();
            cmd.setOod_discountamount(cmd.getOod_totalprice() - mr);
        }else{
            cmd.setOod_discountamount(Float.valueOf(0));
        }
        cmd.setOod_incometaxe(commandeDetailDTO.getOod_incometaxe());


        return commandeDetailsRepository.save(cmd);
    }

    @Override
    public void delete(int id) {
        commandeDetailsRepository.deleteById(id);}

    @Override
    public List<CommandeDetails> findAll() {return commandeDetailsRepository.findAll();}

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
        table.addCell(new Cell().add(new Cell().add("DETAILS COMMANDES").setBold())
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{70f, 90f, 100f, 100f, 100f, 95f});

        tables.addCell(new Cell().add("P.DESIGNATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("P.REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("QUANTITY").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("UNIT PRICE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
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
