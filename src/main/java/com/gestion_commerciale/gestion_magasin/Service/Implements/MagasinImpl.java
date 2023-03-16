package  com.gestion_commerciale.gestion_magasin.Service.Implements;


import com.gestion_commerciale.gestion_magasin.DTO.MagasinDTO;
import com.gestion_commerciale.gestion_magasin.Entity.Magasin;
import com.gestion_commerciale.gestion_magasin.Repository.MagasinRepository;
import com.gestion_commerciale.gestion_magasin.Service.MagasinService;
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

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Random;

@Service
public class MagasinImpl implements MagasinService {

    private final MagasinRepository magasinRepository;

    public MagasinImpl(MagasinRepository magasinRepository) {
        this.magasinRepository = magasinRepository;
    }


    @Override
    public Magasin createmagasin(MagasinDTO magasinDTO) {

        Magasin mag = new Magasin();

        mag.setStr_code(generateId(magasinDTO.getStr_location()));
        mag.setStr_nom(magasinDTO.getStr_nom());
        mag.setStr_manager(magasinDTO.getStr_manager());
        mag.setStr_location(magasinDTO.getStr_location());
        magasinRepository.save(mag);

        return mag;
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
    public Magasin updatemagasin(MagasinDTO magasinDTO) {
        Magasin mag = new Magasin();

        mag.setStr_id(magasinDTO.getStr_id());
        mag.setStr_code(magasinDTO.getStr_code());
        mag.setStr_nom(magasinDTO.getStr_nom());
        mag.setStr_manager(magasinDTO.getStr_manager());
        mag.setStr_location(magasinDTO.getStr_location());
        magasinRepository.save(mag);

        return mag;
    }

    @Override
    public void deletemagasin(int id) {magasinRepository.deleteById(id);}

//    @Override
//    public String generatereport(HttpServletResponse response) throws IOException, JRException {
//
//        List<Magasin> mag = magasinRepository.findAll();
//        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(mag);
//        JasperReport report = JasperCompileManager.compileReport(new FileInputStream("src/main/resources/Magasin.jrxml"));
//        Map<String, Object> parameters = new HashMap<>();
//        JasperPrint print = JasperFillManager.fillReport(report,parameters,datasource);
//        JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
//        response.setContentType("application/pdf");
//
//        return "Edition faite avec succes";
//    }


    @Override
    public String printpdf(HttpServletResponse response, List<Magasin> magasin) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);

        float col = 555f;
        float column[] = {col};
        Table table = new Table(column);

        table.setBackgroundColor(Color.DARK_GRAY).setFontColor(Color.WHITE);
        table.setMarginLeft(10f);
        table.setMarginRight(10f);
        table.addCell(new Cell().add(new Cell().add("LISTE DES MAGASINS")
                .setBold()).setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{70f, 90f, 100f, 90f, 110f, 100f});


        tables.addCell(new Cell().add("CODE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("NOM").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("MANAGER").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("LOCATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE CREATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE UPDATE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));


for (Magasin mag: magasin){
  tables.addCell(new Cell().add(mag.getStr_code()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(mag.getStr_nom()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(mag.getStr_manager()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(mag.getStr_location()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(String.valueOf(mag.getStr_datecreation())).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(String.valueOf(mag.getStr_lastupdate())).setTextAlignment(TextAlignment.CENTER));
}

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }

}
