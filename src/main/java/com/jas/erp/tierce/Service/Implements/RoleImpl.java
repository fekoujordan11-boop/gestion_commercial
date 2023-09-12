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
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.VerticalAlignment;
import com.jas.erp.PersonnalAccount.Service.PersonalAccountService;
import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Utils.ListeCustomer;
import com.jas.erp.tierce.Utils.ListeEmployee;
import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.Enums.Roles;
import com.jas.erp.tierce.Repository.RoleRepo;
import com.jas.erp.tierce.Service.*;
import com.jas.erp.tierce.Utils.ListeSales;
import com.jas.erp.tierce.Utils.ListeSupplier;
import com.jas.erp.tierce.model.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static com.jas.erp.tierce.Enums.DefaultPerson.MORALE;
import static com.jas.erp.tierce.Enums.DefaultPerson.PHYSIQUE;
import static com.jas.erp.tierce.Enums.Roles.*;

@Service
@AllArgsConstructor
public class RoleImpl implements RoleService {

    private final RoleRepo roleRepo;
    private final PersonService personSer;
    private final EmployeeService emService;
    private final SalesRepresentativesService spService;
    private final SupplierService supService;
    private final CustomerService cusService;

    @Override
    public RolePerson create(RoleDTO roleDTO, MultipartFile logo) {
        RolePerson rp = new RolePerson();
        Person per = personSer.create(roleDTO.getPerson(), logo);
        rp.setPerson(per);
        rp.setRole(roleDTO.getRole());
//        switch (roleDTO.getRole()) {
//            case EMPLOYEE -> {
//               Employee em = emService.create(roleDTO.getJob());
//                rp.setJob(em);
//            }
//            case SALESREPRESENTATIVE -> {
//                SalesRepresentatives sp = spService.create(roleDTO.getSales());
//                rp.setSales(sp);
//            }
//             case SUPPLIER -> {
//                Supplier sup = supService.create(roleDTO.getSupplier());
//                rp.setSupplier(sup);
//            }
//             case CUSTOMER -> {
//                Customer cus = cusService.create(roleDTO.getCustomer());
//                rp.setCustomer(cus);
//            }
//            default -> throw new IllegalStateException("Unexpected value: " + roleDTO.getRole());
//        }
        switch (roleDTO.getRole()) {
            case EMPLOYEE:
                Employee em = emService.create(roleDTO.getJob());
                rp.setJob(em);
                break;
            case SALESREPRESENTATIVE:
                SalesRepresentatives sp = spService.create(roleDTO.getSales());
                rp.setSales(sp);
                break;
//            case SUPPLIER:
//                Supplier sup = supService.create(roleDTO.getSupplier());
//                rp.setSupplier(sup);
//                break;
//            case CUSTOMER:
//                Customer cus = cusService.create(roleDTO.getCustomer());
//                rp.setCustomer(cus);
//                break;
            default:
                throw new IllegalStateException("Unexpected value: " + roleDTO.getRole());
        }

        return roleRepo.save(rp);
    }

//    public List<ListeSupplier> findAllBySupplier(){return  roleRepo.findAllBySupplier();}
//    public List<ListeSales> findAllBySales(){return roleRepo.findAllBySales();}
//    public List<ListeCustomer> findAllByCustomer(){return roleRepo.findAllByCustomer();}
//    public List<ListeEmployee> findAllByEmployee(){return roleRepo.findAllByEmployee();}

//    @Override
//    public List<Object> listePerson(Roles roles) {
//        List<Object> resultList = new ArrayList<>();
//        switch (roles) {
//            case EMPLOYEE -> {
//                List<ListeEmployee> employeeList = findAllByEmployee();
//                resultList.addAll(employeeList);
//            }
//            case CUSTOMER -> {
//                List<ListeCustomer> customerList = findAllByCustomer();
//                resultList.addAll(customerList);
//            }
//            case SALESREPRESENTATIVE -> {
//                List<ListeSales> salesList = findAllBySales();
//                resultList.addAll(salesList);
//            }
//            case SUPPLIER -> {
//                List<ListeSupplier> supplierList = findAllBySupplier();
//                resultList.addAll(supplierList);
//            }
//            default -> {
//                // Gérer le cas par défaut ou les autres rôles
//                throw new ApiRequestException("Role non Specifié");
//            }
//        }
//        return resultList;
//    }

    @Override
    public List<RolePerson> listeAllByPerson() {return roleRepo.findAllRole();}

    @Override
    public void printPdf(HttpServletResponse response, Roles roles) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=liste_person.pdf");
        List<RolePerson> role = roleRepo.findAllRole();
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
        Roles type;
        tables.addCell(new Cell().add(String.valueOf(type = roles)).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(LocalDate.now())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));

        Table divides= new Table(colm);
        Border borde = new DashedBorder(Color.GRAY,0.5f);

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        float[] InfoCol={250,100,70,100,70,80};
        Table threeCol = new Table(InfoCol);

        threeCol.addCell(new Cell().add("Noms&Prenoms").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Bank-Nom").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Genre").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        if (roles == EMPLOYEE){
        threeCol.addCell(new Cell().add("Fonction").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Qualite").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("Service").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threeCol.addCell(new Cell().add("BirthDay").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            for (RolePerson rolePerson : role){
                if (rolePerson.getJob() != null){
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getName()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getPrenoms()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getBankName()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getGender()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getJob().getFunction()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getJob().getQualité()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getJob().getService()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getJob().getBirthday())).setTextAlignment(TextAlignment.CENTER));
                }
            }
        } else if (roles == SALESREPRESENTATIVE){
            threeCol.addCell(new Cell().add("Commission").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            threeCol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            threeCol.addCell(new Cell().add("Statut").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            threeCol.addCell(new Cell().add("Reference").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            for (RolePerson rolePerson : role) {
                if (rolePerson.getSales() != null) {
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getName()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getPrenoms()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getBankName()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getPerson().getGender()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSales().getCommissionRate())).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getSales().getDescription()).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSales().getStatus())).setTextAlignment(TextAlignment.CENTER));
                    threeCol.addCell(new Cell().add(rolePerson.getSales().getReference()).setTextAlignment(TextAlignment.CENTER));
                }
            }
        }
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(divider);
        document.add(tables);
        document.add(divides.setBorder(borde));
        document.add(divide.setBorder(bord));
        document.add(image);
        document.add(new Paragraph("\n"));
        document.add(threeCol);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(new Paragraph("\n"));
        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
        document.close();

    }

//    @Override
//    public void printCostSupp(HttpServletResponse response, Roles roles, DefaultPerson defaultPerson) throws IOException {
//        response.setContentType("application/pdf");
//        response.setHeader("Content-Disposition", "attachment; filename=liste_cust_supp.pdf");
//        List<RolePerson> role = roleRepo.findAllRole();
//        PdfWriter pdfWriter = new PdfWriter(response.getOutputStream());
//        PdfDocument pdfDocument = new PdfDocument(pdfWriter);
//        pdfDocument. setDefaultPageSize(PageSize.A4);
//        Document document = new Document(pdfDocument);
//        float col2=190f;
//        float col = 285f;
//        float col1 = col+150f;
//        float[] column = {100f,col1};
//        float[] colm ={col2*3};
//
//        String imgPath = "C:\\Users\\JAS\\Downloads\\JAS logo1.png";
//        ImageData imgData = ImageDataFactory.create(imgPath);
//        imgData.setWidth(90f);
//        imgData.setHeight(90f);
//        Image img = new Image(imgData);
//
//        ImageData imgDates = ImageDataFactory.create(imgPath);
//        Image image = new Image(imgDates);
//
//        float x = pdfDocument.getDefaultPageSize().getWidth()/2-115;
//        float y = pdfDocument.getDefaultPageSize().getHeight()/2-105;
//        image.setFixedPosition(x,y);
//        image.setOpacity(0.3f);
//
//        Table table = new Table(column);
//        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
//        table.addCell(new Cell().add("Liste Tiers").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));
//
//        float[] ordInfo ={300,300};
//        Table tables = new Table(ordInfo);
//        tables.addCell(new Cell().add("Type:").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
//        tables.addCell(new Cell().add("Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());
//        Roles type;
//        tables.addCell(new Cell().add(String.valueOf(type = roles)).setBorder(Border.NO_BORDER));
//        tables.addCell(new Cell().add(String.valueOf(LocalDate.now())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));
//
//        Table divides= new Table(colm);
//        Border borde = new DashedBorder(Color.GRAY,0.5f);
//
//        Border bor = new SolidBorder(Color.GRAY,2f);
//        Table divider = new Table(colm);
//        divider.setBorder(bor);
//
//        Table divide= new Table(colm);
//        Border bord = new DashedBorder(Color.GRAY,0.5f);
//
//        float[] InfoCol={250,100,100,150,100,70};
//        Table threeCol = new Table(InfoCol);
//        if (defaultPerson == MORALE){
//            threeCol.addCell(new Cell().add("Raison Social").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("NUI").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("RCCM").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Representant").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Category").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCol.addCell(new Cell().add("Type").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            for (RolePerson rolePerson : role) {
//                if (roles == CUSTOMER && rolePerson.getCustomer().getMoral_person() != null) {
//                    // Créer la cellule avec une disposition personnalisée
//                    Cell mergedCell = new Cell().setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER);
//                    // Ajouter les valeurs côte à côte
//                    Paragraph nameAndSurname = new Paragraph().add(rolePerson.getPerson().getName()).add(" ").add(rolePerson.getPerson().getPrenoms()).setTextAlignment(TextAlignment.LEFT);
//                    mergedCell.add(nameAndSurname);
//                    threeCol.addCell(new Cell().add(rolePerson.getCustomer().getMoral_person().getRaisonSocial()).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getMoral_person().getNUI())).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getMoral_person().getTradeRegister())).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(mergedCell).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getMoral_person().getCompanyCategory())).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getMoral_person().getCompanyType())).setTextAlignment(TextAlignment.CENTER));
//                }if (roles == SUPPLIER) {
//                     //Créer la cellule avec une disposition personnalisée
//                    Cell mergedCell = new Cell().setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER);
//                    // Ajouter les valeurs côte à côte
//                    Paragraph nameAndSurname = new Paragraph().add(rolePerson.getPerson().getName()).add(" ").add(rolePerson.getPerson().getPrenoms()).setTextAlignment(TextAlignment.LEFT);
//                    mergedCell.add(nameAndSurname);
//                    threeCol.addCell(new Cell().add(rolePerson.getSupplier().getMoral_person().getRaisonSocial()).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSupplier().getMoral_person().getNUI())).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSupplier().getMoral_person().getTradeRegister())).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(mergedCell).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSupplier().getMoral_person().getCompanyCategory())).setTextAlignment(TextAlignment.CENTER));
//                    threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSupplier().getMoral_person().getCompanyType())).setTextAlignment(TextAlignment.CENTER));
//                }
//            }
//        }
//        float[] InfoCol1={250,100,100,150,100};
//        Table threeCols = new Table(InfoCol1);
//        if (defaultPerson == PHYSIQUE) {
//            threeCols.addCell(new Cell().add("Noms&Prénoms").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCols.addCell(new Cell().add("Genre").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCols.addCell(new Cell().add("Address").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCols.addCell(new Cell().add("Ville").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
//            threeCols.addCell(new Cell().add("Pays").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
//            for (RolePerson rolePerson : role) {
//                if ((roles == CUSTOMER && rolePerson.getCustomer().getMoral_person() == null) || (roles == SUPPLIER && rolePerson.getSupplier().getMoral_person() == null)){
//                    //Créer la cellule avec une disposition personnalisée
//                    Cell mergedCell = new Cell().setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER);
//                    // Ajouter les valeurs côte à côte
//                    Paragraph nameAndSurname = new Paragraph().add(rolePerson.getPerson().getName()).add(" ").add(rolePerson.getPerson().getPrenoms()).setTextAlignment(TextAlignment.LEFT);
//                    mergedCell.add(nameAndSurname);
//                    threeCols.addCell(new Cell().add(mergedCell).setTextAlignment(TextAlignment.CENTER));
//                    threeCols.addCell(new Cell().add(rolePerson.getPerson().getGender()).setTextAlignment(TextAlignment.CENTER));
//                    for (Location loc : rolePerson.getPerson().getAddress()) {
//                        threeCols.addCell(new Cell().add(loc.getAddress()).setTextAlignment(TextAlignment.CENTER));
//                        threeCols.addCell(new Cell().add(loc.getCity()).setTextAlignment(TextAlignment.CENTER));
//                        threeCols.addCell(new Cell().add(loc.getCountry()).setTextAlignment(TextAlignment.CENTER));
//                    }
//                }
//            }
//        }
//
//        document.add(table);
//        document.add(new Paragraph("\n"));
//        document.add(divider);
//        document.add(tables);
//        document.add(divides.setBorder(borde));
//        document.add(divide.setBorder(bord));
//        document.add(image);
//        document.add(new Paragraph("\n"));
//        document.add(threeCols);
//        document.add(threeCol);
//        document.add(new Paragraph("\n"));
//        document.add(divide.setBorder(bord));
//        document.add(new Paragraph("\n"));
//        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
//        document.close();
//    }
//
//    @Override
//    public void printTiers(HttpServletResponse response, long id) throws IOException {
//        response.setContentType("application/pdf");
//        response.setHeader("Content-Disposition", "attachment; filename=liste_Tierce.pdf");
//        RolePerson rolePerson = roleRepo.findById(id).orElseThrow(EntityNotFoundException::new);
//        PdfWriter pdfWriter = new PdfWriter(response.getOutputStream());
//        PdfDocument pdfDocument = new PdfDocument(pdfWriter);
//        pdfDocument. setDefaultPageSize(PageSize.A4);
//        Document document = new Document(pdfDocument);
//        float col2=190f;
//        float col = 285f;
//        float col1 = col+150f;
//        float[] column = {100f,col1};
//        float[] colm ={col2*3};
//
//        String imgPath = "C:\\Users\\JAS\\Downloads\\JAS logo1.png";
//        ImageData imgData = ImageDataFactory.create(imgPath);
//        imgData.setWidth(90f);
//        imgData.setHeight(90f);
//        Image img = new Image(imgData);
//
//        ImageData imgDates = ImageDataFactory.create(imgPath);
//        Image image = new Image(imgDates);
//
//        float x = pdfDocument.getDefaultPageSize().getWidth()/2-115;
//        float y = pdfDocument.getDefaultPageSize().getHeight()/2-1;
//        image.setFixedPosition(x,y);
//        image.setOpacity(0.3f);
//
//        Table table = new Table(column);
//        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
//        table.addCell(new Cell().add("Tiers").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));
//
//        float[] ordInfo ={300,250};
//        Table tables = new Table(ordInfo);
//        tables.addCell(new Cell().add("Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBold());
//        tables.addCell(new Cell().add(String.valueOf(LocalDate.now())).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER));
//
//        Table divides= new Table(colm);
//        Border borde = new DashedBorder(Color.GRAY,0.5f);
//
//        Border bor = new SolidBorder(Color.GRAY,2f);
//        Table divider = new Table(colm);
//        divider.setBorder(bor);
//
//        Table divide= new Table(colm);
//        Border bord = new DashedBorder(Color.GRAY,0.5f);
//
//        float[] InfoCol={300,200};
//        Table threeCol = new Table(InfoCol);
//        threeCol.addCell(new Cell().add("Noms").setBold().setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT));
//        threeCol.addCell(new Cell().add(rolePerson.getPerson().getName()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add("Pseudo").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add(rolePerson.getPerson().getPrenoms()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add("Bank-Nom").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add(rolePerson.getPerson().getBankName()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add("Genre").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add(rolePerson.getPerson().getGender()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        threeCol.addCell(new Cell().add("Contact").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//        for (Contact con : rolePerson.getPerson().getContacts()){
//            threeCol.addCell(new Cell().add(con.getConMobilePhoneNumber()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        }
//        threeCol.addCell(new Cell().add("Contatct Fixe").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//        for (Contact con : rolePerson.getPerson().getContacts()){
//            threeCol.addCell(new Cell().add(con.getConFixedPhoneNumber()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        }
//        threeCol.addCell(new Cell().add("Adresse mail").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//        for (Contact con : rolePerson.getPerson().getContacts()){
//            threeCol.addCell(new Cell().add(con.getProfessionalEmail()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        }
//        if (rolePerson.getRole() == EMPLOYEE){
//            threeCol.addCell(new Cell().add("Fonction").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getJob().getFunction()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Qualite").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getJob().getQualité()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Service").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getJob().getService()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("BirthDay").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getJob().getBirthday())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("salaire Net").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getJob().getNetSalary())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("salaire Mensuel").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getJob().getMonthSalary())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Numero Social").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getJob().getSocialNumber())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        }else if (rolePerson.getRole() == SALESREPRESENTATIVE){
//            threeCol.addCell(new Cell().add("Commission ").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getSales().getCommissionRate())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Description").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getSales().getDescription()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Reference").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getSales().getReference()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Card file").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
////            threeCol.addCell(new Cell().add(rolePerson.getSales().getIdCard_file()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        }else if(rolePerson.getRole()==CUSTOMER){
//            threeCol.addCell(new Cell().add("Type client").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getIsDefault())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Acronym").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getCustomer().getMoral_person().getRaisonSocial()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Tax Pay Number").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getCustomer().getMoral_person().getTaxPayerNumber()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("NUI").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getMoral_person().getNUI())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Registre de commerce").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getCustomer().getMoral_person().getTradeRegister()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("TVA").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(String.valueOf(rolePerson.getCustomer().getMoral_person().getTva())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Description").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getCustomer().getMoral_person().getDescription()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add("Site web").setBold().setTextAlignment(TextAlignment.LEFT).setBorder(Border.NO_BORDER));
//            threeCol.addCell(new Cell().add(rolePerson.getCustomer().getMoral_person().getWebsite()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        }
//
//        document.add(table);
//        document.add(new Paragraph("\n"));
//        document.add(divider);
//        document.add(tables);
//        document.add(divides.setBorder(borde));
//        document.add(divide.setBorder(bord));
//        document.add(image);
//        document.add(new Paragraph("\n"));
//        document.add(threeCol);
//        document.add(new Paragraph("\n"));
//        document.add(divide.setBorder(bord));
//        document.add(new Paragraph("\n"));
//        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
//        document.close();
//    }

}
