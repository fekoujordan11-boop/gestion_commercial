package  com.gestion_commerciale.gestion_magasin.Service.Implements;

import com.gestion_commerciale.gestion_magasin.DTO.ResultPrintsec;
import com.gestion_commerciale.gestion_magasin.DTO.SectionDTO;
import com.gestion_commerciale.gestion_magasin.Entity.Magasin;
import com.gestion_commerciale.gestion_magasin.Entity.Section;
import com.gestion_commerciale.gestion_magasin.Repository.MagasinRepository;
import com.gestion_commerciale.gestion_magasin.Repository.SectionRepository;
import com.gestion_commerciale.gestion_magasin.Service.SectionService;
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
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Random;

@Service
public class SectionImpl implements SectionService {

    private final SectionRepository sectionRepository;
    private final MagasinRepository magasinRepository;

    public SectionImpl(SectionRepository sectionRepository, MagasinRepository magasinRepository) {
        this.sectionRepository = sectionRepository;
        this.magasinRepository = magasinRepository;
    }

    @Override
    public Section createsection(SectionDTO sectionDTO) {
        Section sec = new Section();

        sec.setSec_code(generateId(sectionDTO.getSec_description()));
        sec.setSec_manager(sectionDTO.getSec_manager());
        sec.setSec_description(sectionDTO.getSec_description());

        Magasin mag = magasinRepository.findById(sectionDTO.getMagasin()).orElseThrow(EntityNotFoundException::new);
        sec.setMagasin(mag);

        sectionRepository.save(sec);
        return sec;
    }



    public String generateId(String nom){
        long randomId = 0;
        Random rand = new Random();
        String d=nom.substring(0,3);
        randomId = rand.nextLong()/1000000000;
        randomId=randomId/10000000;

        if(randomId<0) {randomId=-randomId;}

        return d+randomId;
    }

    @Override
    public Section updatesection(SectionDTO sectionDTO) {
        Section sec = new Section();

        sec.setSec_id(sectionDTO.getSec_id());
        sec.setSec_code(sectionDTO.getSec_code());
        sec.setSec_manager(sectionDTO.getSec_manager());
        sec.setSec_description(sectionDTO.getSec_description());

        Magasin mag = magasinRepository.findById(sectionDTO.getMagasin()).orElseThrow(EntityNotFoundException::new);
        sec.setMagasin(mag);

        sectionRepository.save(sec);
        return sec;
    }

    @Override
    public void deletesection(int id) {
        sectionRepository.deleteById(id);
    }

//    @Override
//    public String generatereport(HttpServletResponse response) throws IOException, JRException {
//
//        List<Map<String, Object>> sec = sectionRepository.findbyprint();
//        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(sec);
//        JasperReport report = JasperCompileManager.compileReport(new FileInputStream("src/main/resources/Section.jrxml"));
//        Map<String, Object> parameters = new HashMap<>();
//        JasperPrint print = JasperFillManager.fillReport(report,parameters,datasource);
//        JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
//        response.setContentType("application/pdf");
//
//
//
//        return "Edition faite avec succes";
//    }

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
        table.addCell(new Cell().add(new Cell().add("LISTE DES SECTIONS")
                        .setBold()).setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{70f, 90f, 100f, 100f, 100f, 95f});


        tables.addCell(new Cell().add("CODE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("MANAGER").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("MAGASIN").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DESCRIPTION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE CREATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE UPDATE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));

        List<ResultPrintsec> reprisec = sectionRepository.findbysection();

        for (ResultPrintsec rps: reprisec){
            tables.addCell(new Cell().add(rps.getSec_code()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rps.getSec_manager()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rps.getStr_nom()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rps.getSec_description()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rps.getSec_creationdate())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rps.getSec_lastupdate())).setTextAlignment(TextAlignment.CENTER));
        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }
}
