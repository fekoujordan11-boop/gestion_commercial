package com.jas.erp.commande.Service.Implements;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.property.HorizontalAlignment;
import com.itextpdf.layout.property.VerticalAlignment;
import com.jas.erp.commande.DTO.CommandeDTO;
import com.jas.erp.commande.DTO.CommandeDetailDTO;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Service.CommandeService;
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
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.*;

@RequiredArgsConstructor
@Service
public class CommandeImpl implements CommandeService {

    private final CommandeRepository commandeRepository;
    private  final CommandeDetailsRepository commandeDetailsRepository;
    private  final ProductRepo productRepo;

    @Override
    public Commande create(CommandeDTO commandeDTO) {
        Commande com = new Commande();

        List<CommandeDetails> orderDetails = new ArrayList<>();
        for (CommandeDetailDTO commandeDetailDTO : commandeDTO.getCommandeDetails()){
            CommandeDetails cmd = new CommandeDetails();
            Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
            cmd.setOod_productDesignation(product.getDesignation());
            cmd.setOod_productReference(product.getReference());
            cmd.setOod_unitPrice(product.getUnitPrice());
            cmd.setOod_reference(generateComDetailsNumber());
            cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
            cmd.setOod_incomeTAxe(commandeDetailDTO.getOod_incomeTAxe());
            Double pht = cmd.getOod_quantity() * cmd.getOod_unitPrice();
            cmd.setOod_pretaxTotal(pht);
            cmd.setOod_valueAddTAxe(commandeDetailDTO.getOod_valueAddTAxe());
            double ttc1 = 0;double ir = 0;double ttc = 0;
            ir = cmd.getOod_pretaxTotal() * (cmd.getOod_incomeTAxe()/100);
            cmd.setOod_incomeAmount(ir);
            if (cmd.getOod_valueAddTAxe() != 0){
                ttc1 = cmd.getOod_pretaxTotal() * (cmd.getOod_valueAddTAxe()/100);
                ttc = pht + ttc1 + cmd.getOod_incomeAmount();
                cmd.setOod_amountAddTAxe(ttc1);
                cmd.setOod_TotalPrice(ttc);
            }else {
                ttc = pht +  cmd.getOod_incomeAmount();
                cmd.setOod_TotalPrice(ttc);
            }
            cmd.setProduct(product);
            cmd.setCommande(com);
            orderDetails.add(cmd);
        }
        com.setCommandeDetails(orderDetails);

        double tht = 0;
        double ttc = 0;
        double tva = 0;
        double ir = 0;
        for (CommandeDetails commandeDetails : orderDetails){
            tht += commandeDetails.getOod_pretaxTotal();
            ir += commandeDetails.getOod_incomeAmount();
            ttc += commandeDetails.getOod_TotalPrice();
            tva += commandeDetails.getOod_amountAddTAxe();
        }

        com.setOrd_PreTAxAmount(tht);
        com.setOrd_TotalTAxe(ttc);
        com.setOrd_TotalIncome(ir);
        com.setOrd_TotalAddTAxe(tva);
        com.setOrd_TotalAmountLetter(convert(com.getOrd_TotalTAxe()));
        com.setOrd_reference(generateCommandeNumber());
        com.setOrd_IdSupplier(commandeDTO.getOrd_IdSupplier());
        com.setOrd_IdCustomer(commandeDTO.getOrd_IdCustomer());
        com.setOrd_object(commandeDTO.getOrd_object());
        com.setOrd_TypeOrder(commandeDTO.getOrd_TypeOrder());
        com.setOrd_DeliveryDateDesired(commandeDTO.getOrd_DeliveryDateDesired());
        com.setOrd_OrderCategory(commandeDTO.getOrd_OrderCategory());

        return commandeRepository.save(com);
    }

    @Override
    public Commande update(CommandeDTO commandeDTO) {
        Commande com = new Commande();
        com.setOrd_id(commandeDTO.getOrd_IdCustomer());
        List<CommandeDetails> orderDetails = new ArrayList<>();
        for (CommandeDetailDTO commandeDetailDTO : commandeDTO.getCommandeDetails()){
            CommandeDetails cmd = new CommandeDetails();
            cmd.setOod_id(commandeDetailDTO.getOod_id());
            Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
            cmd.setOod_productDesignation(product.getDesignation());
            cmd.setOod_productReference(product.getReference());
            cmd.setOod_unitPrice(product.getUnitPrice());
            cmd.setOod_reference(generateComDetailsNumber());
            cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
            cmd.setOod_incomeTAxe(commandeDetailDTO.getOod_incomeTAxe());
            Double pht = cmd.getOod_quantity() * cmd.getOod_unitPrice();
            cmd.setOod_pretaxTotal(pht);
            cmd.setOod_valueAddTAxe(commandeDetailDTO.getOod_valueAddTAxe());
            double ttc1 = 0;double ir = 0;double ttc = 0;
            ir = cmd.getOod_pretaxTotal() * (cmd.getOod_incomeTAxe()/100);
            cmd.setOod_incomeAmount(ir);
            if (cmd.getOod_valueAddTAxe() != 0){
                ttc1 = cmd.getOod_pretaxTotal() * (cmd.getOod_valueAddTAxe()/100);
                ttc = pht + ttc1 + cmd.getOod_incomeAmount();
                cmd.setOod_amountAddTAxe(ttc1);
                cmd.setOod_TotalPrice(ttc);
            }else {
                ttc = pht +  cmd.getOod_incomeAmount();
                cmd.setOod_TotalPrice(ttc);
            }
            cmd.setProduct(product);
            cmd.setCommande(com);
            orderDetails.add(cmd);
        }
        com.setCommandeDetails(orderDetails);

        double tht = 0;
        double ttc = 0;
        double tva = 0;
        double ir = 0;
        for (CommandeDetails commandeDetails : orderDetails){
            tht += commandeDetails.getOod_pretaxTotal();
            ir += commandeDetails.getOod_incomeAmount();
            ttc += commandeDetails.getOod_TotalPrice();
            tva += commandeDetails.getOod_amountAddTAxe();
        }
        com.setOrd_PreTAxAmount(tht);
        com.setOrd_TotalTAxe(ttc);
        com.setOrd_TotalIncome(ir);
        com.setOrd_TotalAddTAxe(tva);
        com.setOrd_TotalAmountLetter(convert(com.getOrd_TotalTAxe()));
        com.setOrd_reference(generateCommandeNumber());
        com.setOrd_IdSupplier(commandeDTO.getOrd_IdSupplier());
        com.setOrd_IdCustomer(commandeDTO.getOrd_IdCustomer());
        com.setOrd_object(commandeDTO.getOrd_object());
        com.setOrd_TypeOrder(commandeDTO.getOrd_TypeOrder());
        com.setOrd_DeliveryDateDesired(commandeDTO.getOrd_DeliveryDateDesired());
        com.setOrd_OrderCategory(commandeDTO.getOrd_OrderCategory());

        return commandeRepository.save(com);
    }

    @Override
    public void delete(int id) {
        commandeRepository.deleteById(id);}

    @Override
    public List<Commande> findAll() {return commandeRepository.findAll();}

    @Override
    public Optional<Commande> getOrder(int id) {return commandeRepository.findById(id);}

    @Override
    public String printPdf(HttpServletResponse response,int id) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        Commande commande = commandeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Order not found"));

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {100f,col1};
        float colm[]={col2*3};

        String imgpth = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgdata = ImageDataFactory.create(imgpth);
        Image img = new Image(imgdata);

        String imgpath = "https://www.emploi.cm/sites/emploi.cm/files/styles/medium/public/logo/jas.png?itok=kLWuUerN";
        ImageData imgdatas = ImageDataFactory.create(imgpath);
        Image image = new Image(imgdatas);

        float x = pdfDocument.getDefaultPageSize().getWidth()/2-115;
        float y = pdfDocument.getDefaultPageSize().getHeight()/2-105;
        image.setFixedPosition(x,y);
        image.setOpacity(0.3f);


        Table table = new Table(column);
        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add("ORDER FORM").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f).setVerticalAlignment(VerticalAlignment.MIDDLE));


        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Order N°").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
        tables.addCell(new Cell().add("Order Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());

        tables.addCell(new Cell().add(commande.getOrd_reference()).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(commande.getOrd_CreateDate())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));

        Table divides= new Table(colm);
        Border borde = new DashedBorder(Color.GRAY,0.5f);

        float Infos[]={120,120,150,200};
        Table bilshi = new Table(Infos);

        bilshi.addCell(new Cell(0,4).add("Shipping/Billing Information").setBold()
                .setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setFontSize(12.5f));

        bilshi.addCell(new Cell().add("Name supplier").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Reference").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Name Customer").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());
        bilshi.addCell(new Cell().add("Date pour livraison").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBold());

         bilshi.addCell(new Cell().add(String.valueOf(commande.getOrd_IdSupplier())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        bilshi.addCell(new Cell().add("commande").setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        bilshi.addCell(new Cell().add(String.valueOf(commande.getOrd_IdCustomer())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        bilshi.addCell(new Cell().add(String.valueOf(commande.getOrd_DeliveryDateDesired())).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");

        float Infocol[]={170,100,100,100,100,100,100,100};
        Table threecol = new Table(Infocol);

        threecol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Quantity").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Unite").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Prix.U").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("HT").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("IR(%)").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("TVA(%)").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("TTC").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        NumberFormat numberFormat = NumberFormat.getNumberInstance(Locale.UK);
        for (CommandeDetails commandeDetails : commande.getCommandeDetails()){
            threecol.addCell(new Cell().add(commandeDetails.getOod_productDesignation()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getOod_quantity()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(commandeDetails.getProduct().getUnit().getSymbol()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getOod_unitPrice()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getOod_pretaxTotal()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getOod_incomeTAxe()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getOod_valueAddTAxe()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getOod_TotalPrice()))).setTextAlignment(TextAlignment.CENTER));
        }

        float bilan[] = {100,120};
        Table bil = new Table(bilan);
        bil.setHorizontalAlignment(HorizontalAlignment.RIGHT);
        bil.setMarginTop(4f);
        bil.addCell(new Cell().add("Hors Taxe").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getOrd_PreTAxAmount()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Total IR").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getOrd_TotalIncome()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("TVA").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getOrd_TotalAddTAxe()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Net à payer").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getOrd_TotalTAxe()))).setTextAlignment(TextAlignment.CENTER));


        float wordletter[]={300,300};
        Table letter = new Table(wordletter);
        letter.addCell(new Cell().add("Arrêtée le present bon de commande a la somme de:").setBold().setBorder(Border.NO_BORDER));
        letter.addCell(new Cell().add(commande.getOrd_TotalAmountLetter()).setBorder(Border.NO_BORDER).setItalic());

        Paragraph merci = new Paragraph("Nous vous remercions de votre confiance").setTextAlignment(TextAlignment.CENTER);

        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(divider);
        document.add(new Paragraph("\n"));
        document.add(tables);

        document.add(divides.setBorder(borde));
        document.add(new Paragraph("\n"));
        document.add(bilshi);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(product.setBold());
        document.add(image);
        document.add(threecol);
        document.add(bil);
        document.add(new Paragraph("\n"));
        document.add(letter);
        document.add(new Paragraph("\n"));
        document.add(divide.setBorder(bord));
        document.add(new Paragraph("\n"));
        document.add(divider.setBorder(new SolidBorder(Color.GRAY,1)).setMarginBottom(15f));
        document.add(merci);
        document.close();
        return "edition faite avec succes";
    }

    public String generateCommandeNumber(){
        int lastId;
        if (commandeRepository.lastId() == null) {
            lastId = 1;
        } else {
            lastId = commandeRepository.lastId() +1;
        }
        String reference = String.format("%05d", lastId);
        return "ORD-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }

    private String generateComDetailsNumber() {
        int lastId;
        if (commandeDetailsRepository.lastId() == null) {
            lastId = 1;
        } else {
            lastId = commandeDetailsRepository.lastId() +1;
        }
        String reference = String.format("%05d", lastId);
        return "COMD-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }

    private final String[] units = {"zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf","dix", "onze", "douze", "treize", "quatorze", "quinze", "seize", "dix-sept", "dix-huit", "dix-neuf"};

    private final String[] tens = {"", "", "vingt", "trente", "quarante", "cinquante", "soixante", "soixante-dix", "quatre-vingt", "quatre-vingt-dix"};

    @Override
    public String convert(double montant) {
        int montantEntier = (int) montant;
        int cents = (int) ((montant - montantEntier) * 100);
        StringBuilder sb = new StringBuilder();
        sb.append(convertNumber(montantEntier));
        sb.append(" francs ");
        if (cents > 0) {
            sb.append("et ");
            sb.append(convertNumber(cents));
            sb.append(" centimes");
        }
        return sb.toString();
    }

    private String convertNumber(int number) {
        if (number < 20) {
            return units[number];
        }
        if (number < 100) {
            int unit = number % 10;
            int ten = number / 10;
            String result = tens[ten];
            if (unit > 0) {
                if (ten == 7 || ten == 9) {
                    unit += 10;
                    result = tens[ten - 1];
                }
                result += "-" + units[unit];
            }
            return result;
        }
        if (number < 1000) {
            int hundred = number / 100;
            int rest = number % 100;
            String result = "";
            if (hundred > 1) {
                result = units[hundred] + " cent";
            } else {
                result = "cent";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        if (number < 1000000) {
            int thousand = number / 1000;
            int rest = number % 1000;
            String result = "";
            if (thousand > 1) {
                result = convertNumber(thousand) + " mille";
            } else {
                result = "mille";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        if (number < 1000000000) {
            int million = number / 1000000;
            int rest = number % 1000000;
            String result = "";
            if (million > 1) {
                result = convertNumber(million) + " million";
            } else {
                result = "million";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        throw new IllegalArgumentException("Le montant est trop grand !");
    }


}
