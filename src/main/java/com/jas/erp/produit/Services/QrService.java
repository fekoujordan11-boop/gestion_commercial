package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.ProductQRDTO;
import com.jas.erp.produit.DTOS.QRcodeDTO;
import com.jas.erp.produit.Models.QrCode;


public interface QrService {
    byte[] generateQR(ProductQRDTO productDTO, int width, int height);
    QrCode saveQrcode(QRcodeDTO qRcodeDTO, ProductQRDTO productQRDTO, int width, int height);
   // byte[] generatedQr(ProductDTO productDTO, OutputStream outputStream) throws WriterException, IOException;
}
