package com.jas.erp.magasin.Service.Implements;

import com.jas.erp.magasin.utils.ResultPrintSec;
import com.jas.erp.magasin.DTO.SectionDTO;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Entity.Section;
import com.jas.erp.magasin.Repository.MagasinRepository;
import com.jas.erp.magasin.Repository.SectionRepository;
import com.jas.erp.magasin.Service.SectionService;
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
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class SectionImpl implements SectionService {

    private final SectionRepository sectionRepository;
    private final MagasinRepository magasinRepository;
    private final RoleRepo roleRepo;


    @Override
    public Section createSection(SectionDTO sectionDTO, int magId ,long id) {
        Section sec = new Section();
        Magasin mag = magasinRepository.findById(magId).orElseThrow(EntityNotFoundException::new);
        sec.setMagasin(mag);
        RolePerson rp = roleRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        sec.setRolePerson(rp);
        sec.setCodec(generateId());
        sec.setManager(rp.getPerson().getName());
        sec.setDescription(sectionDTO.getDescription());
        sectionRepository.save(sec);
        return sec;
    }

    @Override
    public Section updateSection(SectionDTO sectionDTO, int id, int magId, long perId) {
        Section sec = sectionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        Magasin mag = magasinRepository.findById(magId).orElseThrow(EntityNotFoundException::new);
        sec.setMagasin(mag);
        RolePerson rp = roleRepo.findById(perId).orElseThrow(EntityNotFoundException::new);
        sec.setRolePerson(rp);
        sec.setManager(rp.getPerson().getName());
        sec.setDescription(sectionDTO.getDescription());
        sectionRepository.save(sec);
        return sec;
    }

    @Override
    public void deleteSection(int id) {
        sectionRepository.deleteById(id);
    }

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

        List<ResultPrintSec> reprisec = sectionRepository.findBySection();

        for (ResultPrintSec rps: reprisec){
            tables.addCell(new Cell().add(rps.getCodec()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rps.getManager()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rps.getNom()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(rps.getDescription()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rps.getCreationDate())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(rps.getLastUpdate())).setTextAlignment(TextAlignment.CENTER));
        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }

    public String generateId(){
        int lastID;
        if (sectionRepository.lastId() == null){
            lastID = 1;
        }else {
            lastID = sectionRepository.lastId() + 1;
        }
        String reference = String.format("%05d", lastID);
        return "SEC-"+reference;
    }
}
