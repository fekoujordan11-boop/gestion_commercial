package com.jas.erp.produit.Controllers;


import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.DTOS.ProductQRDTO;
import com.jas.erp.produit.DTOS.QRcodeDTO;
import com.jas.erp.produit.Models.QrCode;
import com.jas.erp.produit.Services.QrService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Qr")
@AllArgsConstructor
public class QRcodeController {

    private static final int WIDTH =500 ;
    private static final int HEIGHT =500 ;
    private final QrService qrService;

    @GetMapping("/generate")
    public ResponseEntity<byte[]>getQrCode(@RequestBody ProductDTO productDTO){
        ProductDTO contentToGenerateQrCode=productDTO;
        byte[] qrCode = qrService.generateQR(productDTO,WIDTH,HEIGHT);
        return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(qrCode);
    }


    @PostMapping("/save")
    public ResponseEntity<QrCode> saveQr(@RequestParam QRcodeDTO qRcodeDTO, @RequestParam ProductDTO productDTO, @RequestParam  int width, @RequestParam  int height){
        return new ResponseEntity<>(qrService.saveQrcode( productDTO, width, height), HttpStatus.CREATED);
    }
}
