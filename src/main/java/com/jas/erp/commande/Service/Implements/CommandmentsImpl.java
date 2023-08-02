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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;


import javax.persistence.EntityNotFoundException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static com.jas.erp.commande.Enums.TypeOrder.PURCHASE;
import static com.jas.erp.commande.Enums.TypeOrder.SALES;
import static com.jas.erp.tierce.Enums.Regime.*;


@RequiredArgsConstructor
@Service
public class CommandmentsImpl implements CommandeDetailsService {

    private  final CommandeDetailsRepository commandeDetailsRepository;
    private final CommandeRepository commandeRepository;
    private  final ProductRepo productRepo;

    @Override
    public CommandeDetails create(CommandeDetailDTO commandeDetailDTO,int id) {

        CommandeDetails cmd = new CommandeDetails();
        return getCommandeDetails(commandeDetailDTO, id, cmd);

    }

    private CommandeDetails getCommandeDetails(CommandeDetailDTO commandeDetailDTO, int id, CommandeDetails cmd) {
        Commande commande = commandeRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        cmd.setCommande(commande);
        Product product = productRepo.findById(commandeDetailDTO.getProduct()).orElseThrow(EntityNotFoundException::new);
        cmd.setProduct(product);
        cmd.setProductDesignation(product.getDesignation());
        cmd.setProductReference(product.getReference());
        cmd.setUnitPrice(product.getUnitPrice());
        cmd.setReference(generateComDetailsNumber());
        cmd.setQuantity(commandeDetailDTO.getQuantity());
        double pht = cmd.getQuantity() * cmd.getUnitPrice();
        double dr = 0;
        if (cmd.getCommande().getTypeOrder()==SALES){
            cmd.setDiscountRates(commandeDetailDTO.getDiscountRates());
            if (cmd.getDiscountRates() != 0){
                dr = pht * (cmd.getDiscountRates()/100);
                cmd.setPretaxTotal(pht - dr);
            }else{
                cmd.setPretaxTotal(pht);
            }
        }else if (cmd.getCommande().getTypeOrder()==PURCHASE){
            cmd.setPretaxTotal(pht);
        }
        double ttc1 = 0;
        double ttc = 0;
        if (cmd.getCommande().getRolePerson().getSupplier().getMoral_person().getRegime() == SIMPLIFIE){
            cmd.setIncomeTAxe(commandeDetailDTO.getIncommodeTAAxe());
            cmd.setIncomeAmount(cmd.getPretaxTotal() * (cmd.getIncomeTAxe()/100));
            ttc = pht +  cmd.getIncomeAmount();
            cmd.setTotalPrice(ttc);
        }else
        if (cmd.getCommande().getRolePerson().getSupplier().getMoral_person().getRegime() == REEL){
            cmd.setValueAddTAxe(cmd.getCommande().getRolePerson().getSupplier().getMoral_person().getTva());
            cmd.setIncomeTAxe(commandeDetailDTO.getIncommodeTAAxe());
            cmd.setIncomeAmount(cmd.getPretaxTotal() * (cmd.getIncomeTAxe()/100));
            ttc1 = cmd.getPretaxTotal() * (cmd.getValueAddTAxe()/100);
            ttc = pht + ttc1 + cmd.getIncomeAmount();
            cmd.setAmountAddTAxe(ttc1);
            cmd.setTotalPrice(ttc);
        }else
        if (cmd.getCommande().getRolePerson().getCustomer().getMoral_person().getRegime() == IMPOT_LIBERATOIRE){
            cmd.setTotalPrice(cmd.getPretaxTotal());
        }
        commande.getCommandeDetails().add(cmd);
        commande.setPreTAxAmount(commande.getPreTAxAmount() + cmd.getPretaxTotal());
        commande.setTotalTAxe(commande.getTotalTAxe() + cmd.getTotalPrice());
        commande.setTotalIncome(commande.getTotalIncome() + cmd.getIncomeAmount());
        commande.setTotalAmountLetter(convert(commande.getTotalTAxe()));

        return    commandeDetailsRepository.save(cmd);
    }

    @Override
    public CommandeDetails update(CommandeDetailDTO commandeDetailDTO,int id,int ide) {
        CommandeDetails cmd = commandeDetailsRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        return getCommandeDetails(commandeDetailDTO, ide, cmd);
    }

    @Override
    public void delete(int id) {
        commandeDetailsRepository.deleteById(id);}

    @Override
    public List<CommandeDetails> findAll() {return commandeDetailsRepository.findAll();}


    private String generateComDetailsNumber() {
        int lastId  ;
        if (commandeDetailsRepository.lastId() == null){
            lastId = 1;
        } else {
            lastId = commandeDetailsRepository.lastId()+1;
        }
        String reference = String.format("%05d", lastId);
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
