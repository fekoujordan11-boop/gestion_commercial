package com.jas.erp.commande.Service.Implements;

import com.jas.erp.commande.DTO.CommandeDetailDTO;
import com.jas.erp.commande.Models.Commande;
import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.commande.Repository.CommandeDetailsRepository;
import com.jas.erp.commande.Repository.CommandeRepository;
import com.jas.erp.commande.Service.CommandeDetailsService;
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
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;


@RequiredArgsConstructor
@Service
public class CommandedetailsImpl implements CommandeDetailsService {

    private  final CommandeDetailsRepository commandeDetailsRepository;
    private final CommandeRepository commandeRepository;
    private  final ProductRepo productRepo;

    @Override
    public CommandeDetails create(CommandeDetailDTO commandeDetailDTO) {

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
        cmd.setOod_valueaddtaxe(commandeDetailDTO.getOod_valueaddtaxe());
        double ttc1 = 0;double ir = 0;double ttc = 0;
        ir = cmd.getOod_pretaxtotal() * (cmd.getOod_incometaxe()/100);
        cmd.setOod_incomeamount(ir);
        if (cmd.getOod_valueaddtaxe() != 0){
            ttc1 = cmd.getOod_pretaxtotal() * (cmd.getOod_valueaddtaxe()/100);
            ttc = pht + ttc1 + cmd.getOod_incomeamount();
            cmd.setOod_amountaddtaxe(ttc1);
            cmd.setOod_totalprice(ttc);
        }else {
            ttc = pht +  cmd.getOod_incomeamount();
            cmd.setOod_totalprice(ttc);
        }
        cmd.setProduct(product);
        Commande commande = commandeRepository.findById(commandeDetailDTO.getCommande()).orElseThrow(EntityNotFoundException::new);
        cmd.setCommande(commande);
        commande.getCommandedetails().add(cmd);
        commande.setOrd_pretaxamount(commande.getOrd_pretaxamount() + cmd.getOod_pretaxtotal());
        commande.setOrd_totaltaxe(commande.getOrd_totaltaxe() + cmd.getOod_totalprice());
        commande.setOrd_totalincome(commande.getOrd_totalincome() + cmd.getOod_incomeamount());
        commande.setOrd_totalamountletter(convert(commande.getOrd_totaltaxe()));

            return    commandeDetailsRepository.save(cmd);

    }

    @Override
    public CommandeDetails update(CommandeDetailDTO commandeDetailDTO,int id,int ide) {
        CommandeDetails cmd = commandeDetailsRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
        cmd.setOod_productdesignation(product.getDesignation());
        cmd.setOod_productreference(product.getReference());
        cmd.setOod_unitprice(product.getUnitPrice());
        cmd.setOod_reference(generateComDetailsNumber());
        cmd.setOod_quantity(commandeDetailDTO.getOod_quantity());
        cmd.setOod_incometaxe(commandeDetailDTO.getOod_incometaxe());
        Double pht = cmd.getOod_quantity() * cmd.getOod_unitprice();
        cmd.setOod_pretaxtotal(pht);
        cmd.setOod_valueaddtaxe(commandeDetailDTO.getOod_valueaddtaxe());
        double ttc1 = 0;double ir = 0;double ttc = 0;
        ir = cmd.getOod_pretaxtotal() * (cmd.getOod_incometaxe()/100);
        cmd.setOod_incomeamount(ir);
        if (cmd.getOod_valueaddtaxe() != 0){
            ttc1 = cmd.getOod_pretaxtotal() * (cmd.getOod_valueaddtaxe()/100);
            ttc = pht + ttc1 + cmd.getOod_incomeamount();
            cmd.setOod_amountaddtaxe(ttc1);
            cmd.setOod_totalprice(ttc);
        }else {
            ttc = pht +  cmd.getOod_incomeamount();
            cmd.setOod_totalprice(ttc);
        }
        cmd.setProduct(product);
        Commande commande = commandeRepository.findById(ide).orElseThrow(EntityNotFoundException::new);
        cmd.setCommande(commande);
        commande.getCommandedetails().add(cmd);
        commande.setOrd_pretaxamount(commande.getOrd_pretaxamount() + cmd.getOod_pretaxtotal());
        commande.setOrd_totaltaxe(commande.getOrd_totaltaxe() + cmd.getOod_totalprice());
        commande.setOrd_totalincome(commande.getOrd_totalincome() + cmd.getOod_incomeamount());
        commande.setOrd_totalamountletter(convert(commande.getOrd_totaltaxe()));

        return  commandeDetailsRepository.save(cmd);
    }

    @Override
    public void delete(int id) {
        commandeDetailsRepository.deleteById(id);}

    @Override
    public List<CommandeDetails> findAll() {return commandeDetailsRepository.findAll();}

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
        table.addCell(new Cell().add(new Cell().add("DETAILS COMMANDES").setBold())
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setMarginTop(50f)
                .setPaddingTop(20f)
                .setMarginBottom(50f)
                .setPaddingBottom(20f)
                .setFontSize(30f)
                .setBorder(com.itextpdf.layout.border.Border.NO_BORDER));

        Table tables = new Table(new float[]{90f, 100f, 90f, 100f, 100f});

        tables.addCell(new Cell().add("P.REFERENCE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("P.DESIGNATION").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("QUANTITY").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("UNIT PRICE").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));
        tables.addCell(new Cell().add("Prix HT").setTextAlignment(TextAlignment.CENTER).setBold().setBackgroundColor(new DeviceRgb(63,169,219)).setFontColor(Color.WHITE));


        List<CommandeDetails> cmd = commandeDetailsRepository.findAll();

        for (CommandeDetails cmdd: cmd){
            tables.addCell(new Cell().add(String.valueOf(cmdd.getOod_productreference())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(cmdd.getOod_productdesignation()).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(cmdd.getOod_quantity())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(cmdd.getOod_unitprice())).setTextAlignment(TextAlignment.CENTER));
            tables.addCell(new Cell().add(String.valueOf(cmdd.getOod_pretaxtotal())).setTextAlignment(TextAlignment.CENTER));
        }

        Document document = new Document(pdfDocument);
        document.add(table);
        document.add(new Paragraph("\n"));
        document.add(tables);
        document.close();
        return "edition faite avec succes";
    }

    private String generateComDetailsNumber() {
        int last = commandeDetailsRepository.lastId()+1;
        String reference = String.format("%05d", last);
        return "COMD-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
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
