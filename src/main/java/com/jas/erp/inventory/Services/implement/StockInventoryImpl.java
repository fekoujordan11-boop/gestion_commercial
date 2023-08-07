package com.jas.erp.inventory.Services.implement;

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
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.layout.property.VerticalAlignment;
import com.jas.erp.inventory.DTO.ListeInventaire;
import com.jas.erp.inventory.DTO.StockInventoryDTO;
import com.jas.erp.inventory.Services.StockInventoryService;
import com.jas.erp.inventory.models.StockInventory;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.inventory.repositories.StockInventoryRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Optional;


@Service
@AllArgsConstructor
public class StockInventoryImpl implements StockInventoryService {

    private final StockInventoryRepository stiRepo;
    private final ProductRepo prodRepo;

    @Override
    public StockInventory addInventory(StockInventoryDTO stockInventoryDTO, long prodId) {
        Product prod = prodRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        StockInventory sti = new StockInventory();
        sti.setObservations(prod.getDescription());
        sti.setReference(prod.getReference());
        sti.setStockDifference(prod.getCurrentQuantity());
        sti.setProducts(prod);
        return stiRepo.save(sti);
    }

    @Override
    public String printPdf(HttpServletResponse response, long prodId, Date startDate, Date endDate) throws IOException {
       Product prod = prodRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);

//        Product prod = prodRepo.inventStock(prodId,startDate,endDate);

//        ListeInventaire prod = prodRepo.invent(prodId,startDate,endDate);
        List<StocksEntry> stocksEntryList = prodRepo.stocksEntryList(prod,startDate,endDate);
        List<StockRemoval> stockRemovalList = prodRepo.stockRemovalList(prod,startDate,endDate);

        PdfWriter typewriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(typewriter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {100f,col1};
        float colm[]={col2*3};

        String imgPath ="C:\\Users\\JAS\\Downloads\\JAS logo1.png";
        ImageData imgData = ImageDataFactory.create(imgPath);
        imgData.setWidth(90f);
        imgData.setHeight(90f);
        Image img = new Image(imgData);

        ImageData imgDates = ImageDataFactory.create(imgPath);
        Image image = new Image(imgDates);

        float x = pdfDocument.getDefaultPageSize().getWidth()/2-150;
        float y = pdfDocument.getDefaultPageSize().getHeight()/2-150;
        image.setFixedPosition(x,y);
        image.setOpacity(0.3f);


        Table table = new Table(column);
        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add("INVENTORY SHEET").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));


        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Inventory N°").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
        tables.addCell(new Cell().add("Inventory Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());

//        tables.addCell(new Cell().add(prod.getReference()).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(LocalDate.now())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));

        Table divides= new Table(colm);
        Border borde = new DashedBorder(Color.GRAY,0.5f);

        float Infos[]={150,150,150,150,150};
        Table bilshi = new Table(Infos);

        bilshi.addCell(new Cell().add("Reference").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Designation").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Stock Min").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Stock Max").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Stock actuel").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());

//        bilshi.addCell(new Cell().add(prod.getReference()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        bilshi.addCell(new Cell().add(prod.getDesignation()).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        bilshi.addCell(new Cell().add(String.valueOf(prod.getStock_minimum())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        bilshi.addCell(new Cell().add(String.valueOf(prod.getStock_maximum())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
//        bilshi.addCell(new Cell().add(String.valueOf(prod.getCurrentQuantity())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));


        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.CANADA_FRENCH);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        float InfoCol2[]={80,100,100,100};
        Table threecol2 = new Table(InfoCol2);
        threecol2.addCell(new Cell().add("Date").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol2.addCell(new Cell().add("Qtite Entrante").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol2.addCell(new Cell().add("Prix.Achat").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol2.addCell(new Cell().add("Total Entree").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        double qtiteEntry = 0; double amountE=0;
        for (StocksEntry ste : stocksEntryList) {
                threecol2.addCell(new Cell().add(dateFormat.format(ste.getSEN_EntryDate())).setTextAlignment(TextAlignment.CENTER));
                threecol2.addCell(new Cell().add(String.valueOf(ste.getSN_EntryQuantity())).setTextAlignment(TextAlignment.CENTER));
                threecol2.addCell(new Cell().add(String.valueOf(numberFormat.format(ste.getSN_EntryUnitPrice()))).setTextAlignment(TextAlignment.CENTER));
                threecol2.addCell(new Cell().add(String.valueOf(numberFormat.format(ste.getSEN_TotalAmount()))).setTextAlignment(TextAlignment.CENTER));
                qtiteEntry += ste.getSN_EntryQuantity();
                amountE += ste.getSEN_TotalAmount();
        }
        Table threecol3 = new Table(InfoCol2);
        threecol3.addCell(new Cell().add("Date").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol3.addCell(new Cell().add("Qtite sortie").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol3.addCell(new Cell().add("prix ventes").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol3.addCell(new Cell().add("Totale sortie").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        double qtitesort = 0; double amountSort =0;
        for (StockRemoval str : stockRemovalList) {

                threecol3.addCell(new Cell().add(dateFormat.format(str.getOutputDate())).setTextAlignment(TextAlignment.CENTER));
                threecol3.addCell(new Cell().add(String.valueOf(numberFormat.format(str.getBS_ask_quantity()))).setTextAlignment(TextAlignment.CENTER));
                threecol3.addCell(new Cell().add(String.valueOf(numberFormat.format(str.getBS_unit_outPut()))).setTextAlignment(TextAlignment.CENTER));
                threecol3.addCell(new Cell().add(String.valueOf(numberFormat.format(str.getBS_Price_output()))).setTextAlignment(TextAlignment.CENTER));
                qtitesort+= str.getBS_ask_quantity();
                amountSort += str.getBS_Price_output();

        }

        Table parentTable = new Table(2);
        parentTable.setWidth(UnitValue.createPercentValue(100));
        parentTable.addCell(threecol2);
        parentTable.addCell(threecol3);
        parentTable.setBorder(Border.NO_BORDER);

        float bilan[] = {110,100,100,100,110,90,100,100};
        Table bil = new Table(bilan);
        bil.addCell(new Cell().add("Report").setBold().setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(qtiteEntry))).setBold().setTextAlignment(TextAlignment.CENTER));
//        bil.addCell(new Cell().add(numberFormat.format(prod.getUnitPrice())).setTextAlignment(TextAlignment.CENTER).setBold());
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(amountE))).setBold().setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Report").setBold().setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(qtitesort))).setTextAlignment(TextAlignment.CENTER).setBold());
//        bil.addCell(new Cell().add(numberFormat.format(prod.getUnitPrice())).setBold().setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(amountSort))).setTextAlignment(TextAlignment.CENTER).setBold());

        document.add(table);
        document.add(divider);
        document.add(tables);
        document.add(divides.setBorder(borde));
        document.add(new Paragraph("\n"));
        document.add(bilshi);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.add(image);
        document.add(parentTable);
        document.add(bil);
//        document.add(new Paragraph("\n"));
//        document.add(divide.setBorder(bord));
//        document.add(new Paragraph("\n"));
//        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
        document.close();
        return "edition faite avec succes";
    }
}
