package purchase_management.Service.Implements;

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

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import purchase_management.DTO.CommandeDTO;
import purchase_management.Models.Commande;
import purchase_management.Repository.CommandeRepository;
import purchase_management.Service.CommandeService;


import java.io.IOException;
import java.util.List;
import java.util.Optional;


@Service
public class CommandeImpl implements CommandeService {

    private final CommandeRepository commandeRepository;

    public CommandeImpl(CommandeRepository commandeRepository) {
        this.commandeRepository = commandeRepository;
    }

    @Override
    public Commande create(CommandeDTO commandeDTO) {
        return null;
    }

    @Override
    public Commande update(CommandeDTO commandeDTO) {
        return null;
    }

    @Override
    public void delete(int id) {
        commandeRepository.deleteById(id);}

    @Override
    public List<Commande> findAll() {return commandeRepository.findAll();}

    @Override
    public Optional<Commande> getOrder(int id) {return commandeRepository.findById(id);}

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
        table.addCell(new Cell().add(new Cell().add("BON DE COMMANDES").setBold())
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        float colwidth[] = {80,300,100,80};

        Table infostable = new Table(colwidth);

        infostable.addCell(new Cell(0,4).add("Supplier Information"));

        infostable.addCell(new Cell().add("Name"));
        infostable.addCell(new Cell().add("Email"));
        infostable.addCell(new Cell().add("Address"));





        Table tables = new Table(new float[]{90f, 200f, 100f, 100f});

        tables.addCell(new Cell().add("REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DESIGNATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("QUANTITY").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("PRIX.U").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("TOTAL").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));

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
        document.add(infostable);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();

        return "edition faite avec succes";
    }
}
