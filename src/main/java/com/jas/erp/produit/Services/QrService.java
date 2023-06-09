package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.DTOS.ProductQRDTO;
import com.jas.erp.produit.DTOS.QRcodeDTO;
import com.jas.erp.produit.Models.QrCode;


public interface QrService {
    byte[] generateQR(ProductDTO productDTO, int width, int height);
    QrCode saveQrcode( ProductDTO productDTO, int width, int height);
   // byte[] generatedQr(ProductDTO productDTO, OutputStream outputStream) throws WriterException, IOException;
}
