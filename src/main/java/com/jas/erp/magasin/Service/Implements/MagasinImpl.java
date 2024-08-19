package com.jas.erp.magasin.Service.Implements;


import com.jas.erp.magasin.DTO.MagasinDTO;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Repository.MagasinRepository;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.magasin.Response.MagasinUpdateResponse;
import com.jas.erp.magasin.Service.MagasinService;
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

import com.jas.erp.magasin.mappers.MagasinMappers;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class MagasinImpl implements MagasinService {

    private final MagasinRepository magasinRepository;
    private final RoleRepo roleRepo;

    private final MagasinMappers magasinMappers;


    @Override
    public MagasinResponse createMagasin(MagasinDTO magasinDTO, long id) {

        Magasin mag = new Magasin();
        mag.setCode(generateId(magasinDTO.getNom()));
        mag.setNom(magasinDTO.getNom());
        mag.setManager(magasinDTO.getManager());
        mag.setLocation(magasinDTO.getLocation());
        magasinRepository.save(mag);
        return magasinMappers.mapToResponse(mag);
    }

    @Override
    public MagasinUpdateResponse updateMagasin(MagasinDTO magasinDTO, int id, long perId) {
        Magasin mag = magasinRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        mag.setNom(magasinDTO.getNom());
        mag.setManager(magasinDTO.getManager());
        mag.setLocation(magasinDTO.getLocation());
        magasinRepository.save(mag);

        return magasinMappers.mapToUpdateResponse(mag);
    }

    @Override
    public void deleteMagasin(int id) {magasinRepository.deleteById(id);}

    @Override
    public List<MagasinResponse> allMagasin() {
        List<Magasin> magasins = magasinRepository.findAll(Sort.by(Sort.Direction.DESC, "dateCreation"));
        return magasins.stream().map(magasinMappers::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public String printPdf(HttpServletResponse response, List<Magasin> magasin) throws IOException {

        PdfWriter typewriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(typewriter);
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
  tables.addCell(new Cell().add(mag.getCode()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(mag.getNom()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(mag.getManager()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(mag.getLocation()).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(String.valueOf(mag.getDateCreation())).setTextAlignment(TextAlignment.CENTER));
    tables.addCell(new Cell().add(String.valueOf(mag.getLastUpdate())).setTextAlignment(TextAlignment.CENTER));
}

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }

    public String generateId(String nom){
        int lastID;
        if (magasinRepository.lastId() == null){
            lastID = 1;
        }else {
            lastID = magasinRepository.lastId() + 1;
        }
        String reference = String.format("%05d", lastID);
        return nom+"-"+reference;
    }

}
