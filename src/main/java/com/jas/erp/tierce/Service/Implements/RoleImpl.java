package com.jas.erp.tierce.Service.Implements;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.HorizontalAlignment;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.VerticalAlignment;
import com.jas.erp.PersonnalAccount.Model.PersonalAccount;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static com.jas.erp.tierce.Enums.Roles.*;

@Service
@AllArgsConstructor
public class RoleImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final RolePerson rolePerson;
    private final PersonService personSer;
//  private final PersonRepo personRepo;
    private final EmployeeService emService;
    private final SalesRepresentativesService spService;
    private final SupplierService supService;
    private final CustomerService cusService;
    private final PersonalAccountService personalService;

    @Override
    public RolePerson create(RoleDTO roleDTO) {
        RolePerson rp = new RolePerson();
        Person per = personSer.create(roleDTO.getPerson());
        rp.setPerson(per);
        rp.setRole(roleDTO.getRole());
        switch (roleDTO.getRole()) {
            case EMPLOYEE -> {
               Employee em = emService.create(roleDTO.getJob());
                rp.setJob(em);
            }
            case SALESREPRESENTATIVE -> {
                SalesRepresentatives sp = spService.create(roleDTO.getSales());
                rp.setSales(sp);
            }
             case SUPPLIER -> {
                Supplier sup = supService.create(roleDTO.getSupplier());
                rp.setSupplier(sup);
            }
             case CUSTOMER -> {
                Customer cus = cusService.create(roleDTO.getCustomer());
                rp.setCustomer(cus);
            }
            default -> throw new IllegalStateException("Unexpected value: " + roleDTO.getRole());
        }
        PersonalAccount pers = personalService.create(roleDTO.getPersonnalAccount());
        rp.setPersonalAccount(pers);
        return roleRepo.save(rp);
    }

    @Override
    public String printPdf(HttpServletResponse response) throws IOException {
        List<RolePerson> role = roleRepo.findAll();
        PdfWriter pdfWriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfWriter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float[] column = {100f,col1};
        float[] colm ={col2*3};

        String imgPath = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgData = ImageDataFactory.create(imgPath);
        Image img = new Image(imgData);

        ImageData imgDate = ImageDataFactory.create(imgPath);
        Image image = new Image(imgDate);

        float x = pdfDocument.getDefaultPageSize().getWidth()/2-115;
        float y = pdfDocument.getDefaultPageSize().getHeight()/2-105;
        image.setFixedPosition(x,y);
        image.setOpacity(0.3f);


        Table table = new Table(column);
        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add("Liste Tiers").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));


        float[] ordInfo ={300,300};
        Table tables = new Table(ordInfo);
        tables.addCell(new Cell().add("Type:").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
        tables.addCell(new Cell().add("Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());

//        tables.addCell(new Cell().add(String.valueOf(role.getRole())).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(LocalDate.now())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));

        Table divides= new Table(colm);
        Border borde = new DashedBorder(Color.GRAY,0.5f);

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");

        float[] InfoCol={170,100,100,100,100,100,100,100};
        Table threeCol = new Table(InfoCol);

        threeCol.addCell(new Cell().add("Noms").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Pseudo").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Bank-Nom").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Genre").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//        if (role.getRole() == EMPLOYEE){
        threeCol.addCell(new Cell().add("Fonction").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Qualite").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Service").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("BirthDay").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//        }else if (role.getRole() == SALESREPRESENTATIVE){
//            threeCol.addCell(new Cell().add("Commission").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Statut").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Reference").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//        }else if (role.getRole() == CUSTOMER || role.getRole() == SUPPLIER){
//            threeCol.addCell(new Cell().add("Acronym").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Type").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Categorie").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//        }

        for (RolePerson rolePerson : role){
            threeCol.addCell(new Cell().add(rolePerson.getPerson().getName()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(rolePerson.getPerson().getPseudo()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(rolePerson.getPerson().getBankName()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(rolePerson.getPerson().getGender()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(rolePerson.getJob().getFunction()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(rolePerson.getJob().getQualité()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(rolePerson.getJob().getService()).setTextAlignment(TextAlignment.CENTER));
            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getJob().getBirthday())).setTextAlignment(TextAlignment.CENTER));
        }

        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(divider);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.add(divides.setBorder(borde));
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.add(image);
        document.add(threeCol);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(new Paragraph("\n"));
        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
        document.close();
        return "edition faite avec succes";
    }
}
