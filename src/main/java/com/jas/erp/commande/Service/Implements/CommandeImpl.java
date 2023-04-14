package com.jas.erp.commande.Service.Implements;

import com.jas.erp.commande.DTO.CommandeDTO;
import com.jas.erp.commande.DTO.CommandeDetailDTO;
import com.jas.erp.commande.Exception.ResourceNotFoundException;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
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
import java.text.SimpleDateFormat;
import java.util.*;

@RequiredArgsConstructor
@Service
public class CommandeImpl implements CommandeService {

    private final CommandeRepository commandeRepository;
    private  final ProductRepo productRepo;

    @Override
    public Commande create(CommandeDTO commandeDTO) {
        Commande com = new Commande();

        List<CommandeDetails> orderDetails = new ArrayList<>();

        for (CommandeDetailDTO commandeDetailDTO : commandeDTO.getCommandedetails()){

            CommandeDetails cmd = new CommandeDetails();

            Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
            cmd.setOod_productdesignation(product.getDesignation());
            cmd.setOod_productreference(product.getReference());
            cmd.setOod_unitprice(product.getUnitPrice());
            cmd.setOod_reference(generateComDetailsNumber());
            cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
            cmd.setOod_incometaxe(commandeDetailDTO.getOod_incometaxe());
            Double pht = cmd.getOod_quantity() * cmd.getOod_unitprice();
            cmd.setOod_pretaxtotal(pht);
            product.setCurrentQuantity(product.getCurrentQuantity()-cmd.getOod_quantity());
            cmd.setProduct(product);
            cmd.setCommande(com);
            orderDetails.add(cmd);
        }
        com.setCommandedetails(orderDetails);
        com.setOrd_valueaddtaxe(commandeDTO.getOrd_valueaddtaxe());
        com.setOrd_discountrates(commandeDTO.getOrd_discountrates());

        double tht = 0;
        double tr = 0;
        double ttc = 0;
        for (CommandeDetails commandeDetails : orderDetails){
            tht += commandeDetails.getOod_pretaxtotal();
        }

        ttc = tht * (1+(com.getOrd_valueaddtaxe()/100));
        if (com.getOrd_discountrates() != null){
            tr = tht * (com.getOrd_discountrates()/100);
            com.setOrd_totaldiscount(tht - tr);
            ttc = com.getOrd_totaldiscount() * (1+(com.getOrd_valueaddtaxe()/100));
        }

        com.setOrd_pretaxamount(tht);
        com.setOrd_totaltaxe((double) Math.round(ttc));
        com.setOrd_totalamountletter(convert(com.getOrd_totaltaxe()));
        com.setOrd_reference(generateCommandeNumber());
        com.setOrd_idsupplier(commandeDTO.getOrd_idsupplier());
        com.setOrd_idcustomer(commandeDTO.getOrd_idcustomer());
        com.setOrd_object(commandeDTO.getOrd_object());
        com.setOrd_typeorder(commandeDTO.getOrd_typeorder());
        com.setOrd_deliverydatedesired(commandeDTO.getOrd_deliverydatedesired());
        com.setOrd_ordercategory(commandeDTO.getOrd_ordercategory());

        return commandeRepository.save(com);
    }

    @Override
    public Commande update(CommandeDTO commandeDTO) {
        Commande com = new Commande();
        com.setOrd_id(commandeDTO.getOrd_id());
        List<CommandeDetails> orderDetails = new ArrayList<>();
        for (CommandeDetailDTO commandeDetailDTO : commandeDTO.getCommandedetails()){

            CommandeDetails cmd = new CommandeDetails();
            cmd.setOod_id(commandeDetailDTO.getOod_id());
            Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
            cmd.setOod_productdesignation(product.getDesignation());
            cmd.setOod_productreference(product.getReference());
            cmd.setOod_unitprice(product.getUnitPrice());
            cmd.setOod_reference(generateComDetailsNumber());
            cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
            cmd.setOod_incometaxe(commandeDetailDTO.getOod_incometaxe());
            Double pht = cmd.getOod_quantity() * cmd.getOod_unitprice();
            cmd.setOod_pretaxtotal(pht);
            product.setCurrentQuantity(product.getCurrentQuantity()-cmd.getOod_quantity());
            cmd.setProduct(product);
            cmd.setCommande(com);
            orderDetails.add(cmd);
        }
        com.setCommandedetails(orderDetails);
        com.setOrd_valueaddtaxe(commandeDTO.getOrd_valueaddtaxe());
        com.setOrd_discountrates(commandeDTO.getOrd_discountrates());

        double tht = 0;
        double tr = 0;
        double ttc = 0;
        for (CommandeDetails commandeDetails : orderDetails){
            tht += commandeDetails.getOod_pretaxtotal();
        }

        ttc = tht * (1+(com.getOrd_valueaddtaxe()/100));
        if (com.getOrd_discountrates() != null){
            tr = tht * (com.getOrd_discountrates()/100);
            com.setOrd_totaldiscount(tht - tr);
            ttc = com.getOrd_totaldiscount() * (1+(com.getOrd_valueaddtaxe()/100));
        }

        com.setOrd_pretaxamount(tht);
        com.setOrd_totaltaxe((double) Math.round(ttc));
        com.setOrd_totalamountletter(convert(com.getOrd_totaltaxe()));
        com.setOrd_reference(generateCommandeNumber());
        com.setOrd_idsupplier(commandeDTO.getOrd_idsupplier());
        com.setOrd_idcustomer(commandeDTO.getOrd_idcustomer());
        com.setOrd_object(commandeDTO.getOrd_object());
        com.setOrd_typeorder(commandeDTO.getOrd_typeorder());
        com.setOrd_deliverydatedesired(commandeDTO.getOrd_deliverydatedesired());
        com.setOrd_ordercategory(commandeDTO.getOrd_ordercategory());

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
    public String printpdf(HttpServletResponse response,int id) throws IOException {

        PdfWriter pdfwritter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(pdfwritter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        Commande commande = commandeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Order not found"));

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {col1};
        float colm[]={col2*3};

        Table table = new Table(column);

        table.addCell(new Cell().add("ORDER FORM").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setPaddingLeft(10f));

        float ordinfo[]={300,300};

        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Order N°").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
        tables.addCell(new Cell().add("Order Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());

        tables.addCell(new Cell().add(commande.getOrd_reference()).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(commande.getOrd_createdate())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));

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

        Border bor = new SolidBorder(Color.GRAY,2f);
        Table divider = new Table(colm);
        divider.setBorder(bor);

        Table divide= new Table(colm);
        Border bord = new DashedBorder(Color.GRAY,0.5f);

        Paragraph product = new Paragraph("Produits");

        float Infocol[]={140,140,140,140};
        Table threecol = new Table(Infocol);

        threecol.addCell(new Cell().add("Description").setBold().setFontColor(Color.WHITE).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.CENTER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Quantity").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Price").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add("Total").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));

        for (CommandeDetails commandeDetails : commande.getCommandedetails()){
            threecol.addCell(new Cell().add(commandeDetails.getOod_productdesignation()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(commandeDetails.getOod_quantity())).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(commandeDetails.getOod_unitprice())).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(commandeDetails.getOod_pretaxtotal())).setTextAlignment(TextAlignment.CENTER));
        }
        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("Total HT").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add(String.valueOf(commande.getOrd_pretaxamount())).setTextAlignment(TextAlignment.CENTER).setFontColor(Color.WHITE).setBackgroundColor(Color.BLACK, 0.7f));

        if (commande.getOrd_totaldiscount() != 0 ){
            threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
            threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
            threecol.addCell(new Cell().add("Remise").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
            threecol.addCell(new Cell().add(String.valueOf(commande.getOrd_discountrates()+"%")).setTextAlignment(TextAlignment.CENTER).setFontColor(Color.WHITE).setBackgroundColor(Color.BLACK, 0.7f));
        }

        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER));
        threecol.addCell(new Cell().add("TTC").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        threecol.addCell(new Cell().add(String.valueOf(commande.getOrd_totaltaxe())).setTextAlignment(TextAlignment.CENTER).setFontColor(Color.WHITE).setBackgroundColor(Color.BLACK, 0.7f));

        float wordletter[]={300,300};
        Table letter = new Table(wordletter);
        letter.addCell(new Cell().add("Arrêtée la presente facture a la somme de:").setBold().setBorder(Border.NO_BORDER));
        letter.addCell(new Cell().add(commande.getOrd_totalamountletter()).setBold().setBorder(Border.NO_BORDER));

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
        document.add(threecol);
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
        long randomId = 0;
        Random rand = new Random();
        randomId = rand.nextLong()/10000000;
        randomId=randomId/100000;
        if(randomId<0) {randomId=-randomId;}

        return "COM-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+ "-" +randomId;
    }

    private String generateComDetailsNumber() {
        long randomId = 0;
        Random rand = new Random();
        randomId = rand.nextLong()/10000000;
        randomId=randomId/100000;
        if(randomId<0) {randomId=-randomId;}

        return "COMDE-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+ "-" +randomId;
    }

    private final String[] units = {"zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf","dix", "onze", "douze", "treize", "quatorze", "quinze", "seize", "dix-sept", "dix-huit", "dix-neuf"};

    private final String[] tens = {"", "", "vingt", "trente", "quarante", "cinquante", "soixante", "soixante-dix", "quatre-vingt", "quatre-vingt-dix"};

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
            String result = units[hundred] + " cent";
            if (hundred > 1) {
                result += "s";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        if (number < 1000000) {
            int thousand = number / 1000;
            int rest = number % 1000;
            String result = convertNumber(thousand) + " mille";
            if (thousand > 1) {
                result += "s";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        if (number < 1000000000) {
            int million = number / 1000000;
            int rest = number % 1000000;
            String result = convertNumber(million) + " million";
            if (million > 1) {
                result += "s";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        throw new IllegalArgumentException("Le montant est trop grand !");
    }

}
