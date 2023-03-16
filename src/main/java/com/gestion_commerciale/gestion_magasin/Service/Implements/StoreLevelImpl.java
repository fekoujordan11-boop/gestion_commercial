package  com.gestion_commerciale.gestion_magasin.Service.Implements;

import com.gestion_commerciale.gestion_magasin.DTO.Resultprintlev;
import com.gestion_commerciale.gestion_magasin.DTO.StoreLevelDTO;
import com.gestion_commerciale.gestion_magasin.Entity.StoreColumn;
import com.gestion_commerciale.gestion_magasin.Entity.StoreLevel;
import com.gestion_commerciale.gestion_magasin.Repository.StoreColumnRepository;
import com.gestion_commerciale.gestion_magasin.Repository.StoreLevelRepository;
import com.gestion_commerciale.gestion_magasin.Service.StoreLevelService;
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
import java.math.BigInteger;
import java.util.List;
import java.util.Random;

@Service
public class StoreLevelImpl implements StoreLevelService {

    private final StoreColumnRepository storeColumnRepository;
    private final StoreLevelRepository storeLevelRepository;

    public StoreLevelImpl(StoreColumnRepository storeColumnRepository, StoreLevelRepository storeLevelRepository) {
        this.storeColumnRepository = storeColumnRepository;
        this.storeLevelRepository = storeLevelRepository;
    }


    @Override
    public StoreLevel createstorelvl(StoreLevelDTO storeLevelDTO) {
        StoreLevel level = new StoreLevel();

        level.setStl_code(generateId());
        level.setStl_nombre(storeLevelDTO.getStl_nombre());
        level.setStl_description(storeLevelDTO.getStl_description());
        StoreColumn col = storeColumnRepository.findById(storeLevelDTO.getStoreColumn()).orElseThrow(EntityNotFoundException::new);
        level.setStoreColumn(col);
        return storeLevelRepository.save(level);
    }

    public int generateId(){

        Random rand = new Random();
        int rnum = rand.nextInt(100);
        String snum = String.valueOf(rnum);
        BigInteger cg = new BigInteger(snum);
        String cd;
        cd = cg.toString();

        return Integer.parseInt(cd);
    }

    @Override
    public StoreLevel updatestorelvl(StoreLevelDTO storeLevelDTO) {
        StoreLevel level = new StoreLevel();

        level.setStl_id(storeLevelDTO.getStl_id());
        level.setStl_code(storeLevelDTO.getStl_code());
        level.setStl_nombre(storeLevelDTO.getStl_nombre());
        level.setStl_description(storeLevelDTO.getStl_description());
        StoreColumn col = storeColumnRepository.findById(storeLevelDTO.getStoreColumn()).orElseThrow(EntityNotFoundException::new);
        level.setStoreColumn(col);
        return storeLevelRepository.save(level);
    }

    @Override
    public void deletestorelvl(int id) {storeLevelRepository.deleteById(id);}

//    @Override
//    public String generatereport(HttpServletResponse response) throws IOException, JRException{
//
//        List<Map<String, Object>> level = storeLevelRepository.findbyprint();
//        JRBeanCollectionDataSource datasource = new JRBeanCollectionDataSource(level);
//        JasperReport report = JasperCompileManager.compileReport(new FileInputStream("src/main/resources/Storelevel.jrxml"));
//        Map<String, Object> parameters = new HashMap<>();
//        JasperPrint print = JasperFillManager.fillReport(report,parameters,datasource);
//        JasperExportManager.exportReportToPdfStream(print, response.getOutputStream());
//        response.setContentType("application/pdf");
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
        table.addCell(new Cell().add(new Cell().add("LISTE DES NIVEAUX")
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
        tables.addCell(new Cell().add("COLONNE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("NOMBRE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DESCRIPTION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE CREATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("DATE UPDATE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));

        List<Resultprintlev> reprisec = storeLevelRepository.findbylevel();

        for (Resultprintlev rpl: reprisec){
            tables.addCell(new Cell().add(String.valueOf(rpl.getStl_code())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getCol_code())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getStl_nombre())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rpl.getStl_description()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getStl_datecreation())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getStl_lastupdate())).setTextAlignment(TextAlignment.CENTER));
        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }
}
