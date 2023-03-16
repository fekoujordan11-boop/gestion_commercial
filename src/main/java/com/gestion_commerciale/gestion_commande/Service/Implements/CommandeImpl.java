package com.gestion_commerciale.gestion_commande.Service.Implements;

import com.gestion_commerciale.gestion_commande.DTO.CommandeDTO;
import com.gestion_commerciale.gestion_commande.Models.Commande;
import com.gestion_commerciale.gestion_commande.Repository.CommandeRepository;
import com.gestion_commerciale.gestion_commande.Service.CommandeService;
import com.itextpdf.kernel.color.Color;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.border.Border;
import com.itextpdf.layout.border.DashedBorder;
import com.itextpdf.layout.border.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import org.springframework.stereotype.Service;


import javax.servlet.http.HttpServletResponse;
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
        Document document = new Document(pdfDocument);

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {col1,col};
        float colm[]={col2*3};
        float cols[]={col2,col2,col2,col2};
        Table table = new Table(column);

        table.addCell(new Cell().add("ORDER FORM").setFontSize(20f).setBorder(Border.NO_BORDER).setBold());
        Table nestedtabe = new Table(new float[]{col1/2,col/2});
        nestedtabe.addCell(getHeaderTextCell("Order N°:"));
        nestedtabe.addCell(getHeaderTextCellValue("RK352485"));
        nestedtabe.addCell(getHeaderTextCell("Order Date:"));
        nestedtabe.addCell(getHeaderTextCellValue("2015/04/07"));

        table.addCell(new Cell().add(nestedtabe).setBorder(Border.NO_BORDER));

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table infostab = new Table(column);
        infostab.addCell(getBillingandShippingCell("Billing information"));
        infostab.addCell(getBillingandShippingCell("Shipping information"));

        Table infostabs = new Table(column);
        infostabs.addCell(getCell10fLeft("name supplier",true));
        infostabs.addCell(getCell10fLeft("name customer",true));
        infostabs.addCell(getCell10fLeft("supplier 1",false));
        infostabs.addCell(getCell10fLeft("customer 1",false));

        Table infostabs1 = new Table(column);
        infostabs.addCell(getCell10fLeft("",true));
        infostabs.addCell(getCell10fLeft("Date livraison",true));
        infostabs.addCell(getCell10fLeft("",false));
        infostabs.addCell(getCell10fLeft("2015/04/07",false));

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");

        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(divider);
        document.add(new Paragraph("\n"));
        document.add(infostab.setMarginBottom(12f));
        document.add(infostabs);
        document.add(infostabs1);
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.close();
        return "edition faite avec succes";
    }
    static Cell getHeaderTextCell(String textValue)
    {
        return new Cell().add(textValue).setBold().setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT);
    }
    static Cell getHeaderTextCellValue(String textValue)
    {
        return new Cell().add(textValue).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
    }
    static Cell getBillingandShippingCell(String textValue)
    {
        return new Cell().add(textValue).setFontSize(12f).setBold().setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
    }
    static  Cell getCell10fLeft(String textValue,Boolean isBold){
        Cell myCell=new Cell().add(textValue).setFontSize(10f).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
        return  isBold ?myCell.setBold():myCell;
    }
}
