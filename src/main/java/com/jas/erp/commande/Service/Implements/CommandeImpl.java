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
import com.jas.erp.tierce.Repository.CustomerRepo;
import com.jas.erp.tierce.Repository.PersonRepo;
import com.jas.erp.tierce.Repository.SupplierRepo;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Supplier;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.jas.erp.commande.Enums.TypeOrder.PURCHASE;
import static com.jas.erp.commande.Enums.TypeOrder.SALES;
import static com.jas.erp.tierce.Enums.Regime.*;

@RequiredArgsConstructor
@Service
public class CommandeImpl implements CommandeService {

    private final CommandeRepository commandeRepository;
    private  final CommandeDetailsRepository commandeDetailsRepository;
    private final SupplierRepo supplierRepo;
    private final CustomerRepo customerRepo;
    private  final ProductRepo productRepo;

    @Override
    public Commande create(CommandeDTO commandeDTO, long id) {
        Commande com = new Commande();
        Customer customer = customerRepo.findById(commandeDTO.getCustomer()).orElseThrow(EntityNotFoundException::new);
        com.setCustomer(customer);
        Supplier supplier = supplierRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        com.setSupplier(supplier);
        List<CommandeDetails> orderDetails = new ArrayList<>();
        for (CommandeDetailDTO commandeDetailDTO : commandeDTO.getCommandeDetails()){
            CommandeDetails cmd = new CommandeDetails();
            Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
            cmd.setProductDesignation(product.getDesignation());
            cmd.setProductReference(product.getReference());
            cmd.setUnitPrice(product.getUnitPrice());
            cmd.setReference(generateComDetailsNumber());
            cmd.setQuantity(commandeDetailDTO.getQuantity());
            double pht = cmd.getQuantity() * cmd.getUnitPrice();
            double dr = 0;
            if (commandeDTO.getTypeOrder() == SALES){
                cmd.setDiscountRates(commandeDetailDTO.getDiscountRates());
                if (cmd.getDiscountRates() != 0){
                    dr = pht * (cmd.getDiscountRates()/100);
                    cmd.setPretaxTotal(pht - dr);
                }else{
                    cmd.setPretaxTotal(pht);
                }
            }else if (commandeDTO.getTypeOrder() == PURCHASE){
                cmd.setPretaxTotal(pht);
            }
            double ttc1 = 0;double ttc = 0;
            if (supplier.getMoral_person().getRegime() == SIMPLIFIE){
                cmd.setIncomeTAxe(commandeDetailDTO.getIncommodeTAAxe());
                cmd.setIncomeAmount(cmd.getPretaxTotal() * (cmd.getIncomeTAxe()/100));
                ttc = pht +  cmd.getIncomeAmount();
                cmd.setTotalPrice(ttc);
            }else
            if (supplier.getMoral_person().getRegime() == REEL){
                cmd.setValueAddTAxe(supplier.getMoral_person().getTva());
                cmd.setIncomeTAxe(commandeDetailDTO.getIncommodeTAAxe());
                cmd.setIncomeAmount(cmd.getPretaxTotal() * (cmd.getIncomeTAxe()/100));
                ttc1 = cmd.getPretaxTotal() * (cmd.getValueAddTAxe()/100);
                ttc = pht + ttc1 + cmd.getIncomeAmount();
                cmd.setAmountAddTAxe(ttc1);
                cmd.setTotalPrice(ttc);
            }else
            if (supplier.getMoral_person().getRegime() == IMPOT_LIBERATOIRE){
                cmd.setTotalPrice(cmd.getPretaxTotal());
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
            tht += commandeDetails.getPretaxTotal();
            ir += commandeDetails.getIncomeAmount();
            ttc += commandeDetails.getTotalPrice();
            tva += commandeDetails.getAmountAddTAxe();
        }
        com.setPreTAxAmount(tht);
        com.setTotalTAxe(ttc);
        com.setTotalIncome(ir);
        com.setTotalAddTAxe(tva);
        com.setTotalAmountLetter(convert(com.getTotalTAxe()));
        com.setReference(generateCommandeNumber());
        com.setObject(commandeDTO.getObject());
        com.setTypeOrder(commandeDTO.getTypeOrder());
        com.setDeliveryDateDesired(commandeDTO.getDeliveryDateDesired());
        com.setOrderCategory(commandeDTO.getOrderedCategory());

        return commandeRepository.save(com);
    }

    @Override
    public Commande update(CommandeDTO commandeDTO) {
        Commande com = new Commande();
        com.setId(commandeDTO.getId());
        List<CommandeDetails> orderDetails = new ArrayList<>();
        for (CommandeDetailDTO commandeDetailDTO : commandeDTO.getCommandeDetails()){
            CommandeDetails cmd = new CommandeDetails();
            cmd.setId(commandeDetailDTO.getId());
            Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
            cmd.setProductDesignation(product.getDesignation());
            cmd.setProductReference(product.getReference());
            cmd.setUnitPrice(product.getUnitPrice());
            cmd.setReference(generateComDetailsNumber());
            cmd.setQuantity(commandeDetailDTO.getQuantity());
            cmd.setIncomeTAxe(commandeDetailDTO.getIncommodeTAAxe());
            double pht = cmd.getQuantity() * cmd.getUnitPrice();
            cmd.setPretaxTotal(pht);
            cmd.setValueAddTAxe(commandeDetailDTO.getValueAddTAxe());
            double ttc1 = 0;double ir = 0;double ttc = 0;
            ir = cmd.getPretaxTotal() * (cmd.getIncomeTAxe()/100);
            cmd.setIncomeAmount(ir);
            if (cmd.getValueAddTAxe() != 0){
                ttc1 = cmd.getPretaxTotal() * (cmd.getValueAddTAxe()/100);
                ttc = pht + ttc1 + cmd.getIncomeAmount();
                cmd.setAmountAddTAxe(ttc1);
                cmd.setTotalPrice(ttc);
            }else {
                ttc = pht +  cmd.getIncomeAmount();
                cmd.setTotalPrice(ttc);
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
            tht += commandeDetails.getPretaxTotal();
            ir += commandeDetails.getIncomeAmount();
            ttc += commandeDetails.getTotalPrice();
            tva += commandeDetails.getAmountAddTAxe();
        }
        com.setPreTAxAmount(tht);
        com.setTotalTAxe(ttc);
        com.setTotalIncome(ir);
        com.setTotalAddTAxe(tva);
        com.setTotalAmountLetter(convert(com.getTotalTAxe()));
        com.setReference(generateCommandeNumber());
        com.setObject(commandeDTO.getObject());
        com.setTypeOrder(commandeDTO.getTypeOrder());
        com.setDeliveryDateDesired(commandeDTO.getDeliveryDateDesired());
        com.setOrderCategory(commandeDTO.getOrderedCategory());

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

        PdfWriter typewriter = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDocument = new PdfDocument(typewriter);
        pdfDocument. setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdfDocument);

        Commande commande = commandeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Order not found"));

        float col2=190f;
        float col = 285f;
        float col1 = col+150f;
        float column[] = {100,col1,100};
        float colm[]={col2*3};

        String imgPath = "C:\\Users\\JAS\\Downloads\\JAS logo1.png";
        ImageData imgData = ImageDataFactory.create(imgPath);
        imgData.setWidth(90f);
        imgData.setHeight(90f);
        Image img = new Image(imgData);

        ImageData imgDates = ImageDataFactory.create(imgPath);
        Image image = new Image(imgDates);

        float x = pdfDocument.getDefaultPageSize().getWidth()/2-150;
        float y = pdfDocument.getDefaultPageSize().getHeight()/2-150;
        image.setFixedPosition(x,y);
        image.setOpacity(0.2f);

        float fos[]={100};
        Table custInfos = new Table(fos);
        custInfos.addCell(new Cell().add(commande.getCustomer().getMoral_person().getRaisonSocial()).setBorder(Border.NO_BORDER).setBold());
        for (Location loc : commande.getCustomer().getRolePerson().getPerson().getAdres()){
            custInfos.addCell(new Cell().add(loc.getAddress()).setBorder(Border.NO_BORDER).setBold());
        }
        custInfos.addCell(new Cell().add(String.valueOf(commande.getCustomer().getRolePerson().getPerson().getCon_mobilePhoneNumber())).setBorder(Border.NO_BORDER).setBold());
        custInfos.addCell(new Cell().add(commande.getCustomer().getMoral_person().getTradeRegister()).setBorder(Border.NO_BORDER).setBold());
        custInfos.addCell(new Cell().add(commande.getCustomer().getMoral_person().getNUI()).setBorder(Border.NO_BORDER).setBold());

        Table table = new Table(column);
        table.addCell(new Cell().add(custInfos).setBorder(Border.NO_BORDER));
        table.addCell(new Cell().add("ORDER FORM").setFontSize(30f).setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.CENTER).setVerticalAlignment(VerticalAlignment.MIDDLE));
        table.addCell(new Cell().add(img).setBorder(Border.NO_BORDER));

        float ordinfo[]={300,300};
        Table tables = new Table(ordinfo);
        tables.addCell(new Cell().add("Order N°").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setMarginLeft(10f).setBold());
        tables.addCell(new Cell().add("Order Date").setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setMarginRight(10f).setBold());

        tables.addCell(new Cell().add(commande.getReference()).setBorder(Border.NO_BORDER));
        tables.addCell(new Cell().add(String.valueOf(commande.getCreateDate())).setBorder(Border.NO_BORDER).setPaddingLeft(220f));

        Table divides= new Table(colm);
        Border borde = new DashedBorder(Color.GRAY,0.5f);

        float Infos[]={200,200,200,200};
        Table bilshi = new Table(Infos);

        bilshi.addCell(new Cell(0,4).add("Shipping/Billing Information").setBold()
                .setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setFontSize(12.5f));

        bilshi.addCell(new Cell().add("Name supplier:").setBorder(Border.NO_BORDER).setBold().setBold());
        bilshi.addCell(new Cell().add(commande.getSupplier().getMoral_person().getRaisonSocial()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT));
        bilshi.addCell(new Cell().add("localisation:").setBorder(Border.NO_BORDER).setBold().setTextAlignment(TextAlignment.RIGHT));
        for (Location loc : commande.getSupplier().getRolePerson().getPerson().getAdres()){
            bilshi.addCell(new Cell().add(loc.getAddress()).setBorder(Border.NO_BORDER));
        }
        bilshi.addCell(new Cell().add("RCCM:").setBorder(Border.NO_BORDER).setBold().setBold());
        bilshi.addCell(new Cell().add(commande.getSupplier().getMoral_person().getTradeRegister()).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT));
        bilshi.addCell(new Cell().add("N°Contribuable:").setBorder(Border.NO_BORDER).setBold().setBold().setTextAlignment(TextAlignment.RIGHT));
        bilshi.addCell(new Cell().add(commande.getSupplier().getMoral_person().getNUI()).setBorder(Border.NO_BORDER));

         bilshi.addCell(new Cell().add("Tel:").setBorder(Border.NO_BORDER).setBold().setBold());
        bilshi.addCell(new Cell().add(String.valueOf(commande.getSupplier().getRolePerson().getPerson().getCon_mobilePhoneNumber())).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT));
        bilshi.addCell(new Cell().add("Date livraison:").setBorder(Border.NO_BORDER).setBold().setBold().setTextAlignment(TextAlignment.RIGHT));
        bilshi.addCell(new Cell().add(String.valueOf(commande.getDeliveryDateDesired())).setBorder(Border.NO_BORDER));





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
            threecol.addCell(new Cell().add(commandeDetails.getProductDesignation()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getQuantity()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(commandeDetails.getProduct().getUnit().getSymbol()).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getUnitPrice()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getPretaxTotal()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getIncomeTAxe()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getValueAddTAxe()))).setTextAlignment(TextAlignment.CENTER));
            threecol.addCell(new Cell().add(String.valueOf(numberFormat.format(commandeDetails.getTotalPrice()))).setTextAlignment(TextAlignment.CENTER));
        }

        float bilan[] = {100,120};
        Table bil = new Table(bilan);
        bil.setHorizontalAlignment(HorizontalAlignment.RIGHT);
        bil.setMarginTop(4f);
        bil.addCell(new Cell().add("Hors Taxe").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getPreTAxAmount()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Total IR").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getTotalIncome()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("TVA").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getTotalAddTAxe()))).setTextAlignment(TextAlignment.CENTER));
        bil.addCell(new Cell().add("Net à payer").setBold().setFontColor(Color.WHITE).setTextAlignment(TextAlignment.CENTER).setBorder(Border.NO_BORDER).setBackgroundColor(Color.BLACK, 0.7f));
        bil.addCell(new Cell().add(String.valueOf(numberFormat.format(commande.getTotalTAxe()))).setTextAlignment(TextAlignment.CENTER));


        float wordletter[]={300,300};
        Table letter = new Table(wordletter);
        letter.addCell(new Cell().add("Arrêtée le present bon de commande a la somme de:").setBold().setBorder(Border.NO_BORDER));
        letter.addCell(new Cell().add(commande.getTotalAmountLetter()).setBorder(Border.NO_BORDER).setItalic());

        Paragraph merci = new Paragraph("Nous vous remercions de votre confiance").setTextAlignment(TextAlignment.CENTER);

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
        int lastId ;
        if (commandeRepository.lastId() == null){
            lastId = 1;
        } else {
            lastId = commandeRepository.lastId() +1;
        }
        String reference = String.format("%05d", lastId);
        return "ORD-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }

    private String generateComDetailsNumber() {
        int lastId  ;
        if (commandeDetailsRepository.lastId() == null){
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
