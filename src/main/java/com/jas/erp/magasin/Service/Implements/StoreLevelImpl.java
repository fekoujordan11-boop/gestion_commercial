package com.jas.erp.magasin.Service.Implements;

import com.jas.erp.magasin.utils.ResultPrintLev;
import com.jas.erp.magasin.DTO.StoreLevelDTO;
import com.jas.erp.magasin.Entity.StoreColumn;
import com.jas.erp.magasin.Entity.StoreLevel;
import com.jas.erp.magasin.Repository.StoreColumnRepository;
import com.jas.erp.magasin.Repository.StoreLevelRepository;
import com.jas.erp.magasin.Service.StoreLevelService;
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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class StoreLevelImpl implements StoreLevelService {

    private final StoreColumnRepository storeColumnRepository;
    private final StoreLevelRepository storeLevelRepository;

    public StoreLevelImpl(StoreColumnRepository storeColumnRepository, StoreLevelRepository storeLevelRepository) {
        this.storeColumnRepository = storeColumnRepository;
        this.storeLevelRepository = storeLevelRepository;
    }


    @Override
    public StoreLevel createStoreLvl(StoreLevelDTO storeLevelDTO) {
        StoreLevel level = new StoreLevel();

        level.setCodeL(generateId());
        level.setNumber(storeLevelDTO.getNumber());
        level.setDescription(storeLevelDTO.getDescription());
        StoreColumn col = storeColumnRepository.findById(storeLevelDTO.getStoreColumn()).orElseThrow(EntityNotFoundException::new);
        level.setStoreColumn(col);
        return storeLevelRepository.save(level);
    }

    @Override
    public StoreLevel updateStoreLvl(StoreLevelDTO storeLevelDTO) {
        StoreLevel level = new StoreLevel();

        level.setId(storeLevelDTO.getId());
        level.setCodeL(generateId());
        level.setNumber(storeLevelDTO.getNumber());
        level.setDescription(storeLevelDTO.getDescription());
        StoreColumn col = storeColumnRepository.findById(storeLevelDTO.getStoreColumn()).orElseThrow(EntityNotFoundException::new);
        level.setStoreColumn(col);
        return storeLevelRepository.save(level);
    }

    @Override
    public void deleteStoreLvl(int id) {storeLevelRepository.deleteById(id);}

    @Override
    public String printPdf(HttpServletResponse response) throws IOException {
        PdfWriter typewriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(typewriter);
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

        List<ResultPrintLev> reprisec = storeLevelRepository.findByLevel();

        for (ResultPrintLev rpl: reprisec){
            tables.addCell(new Cell().add(String.valueOf(rpl.getCode())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getCodes())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getNumber())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rpl.getDescription()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getDateCreation())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rpl.getLastUpdate())).setTextAlignment(TextAlignment.CENTER));
        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }

    public int generateId(){
        int lastID;
        if (storeLevelRepository.lastId() == null){
            lastID = 1;
        }else {
            lastID = storeLevelRepository.lastId() + 1;
            }
    String reference = String.format("%05d", lastID);
        return Integer.parseInt(reference);
    }

}
