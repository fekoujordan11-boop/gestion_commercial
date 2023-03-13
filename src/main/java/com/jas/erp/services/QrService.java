package com.jas.erp.services;

import com.jas.erp.dto.ProductQRDTO;
import com.jas.erp.dto.QRcodeDTO;
import com.jas.erp.models.QrCode;


public interface QrService {
    byte[] generateQR(ProductQRDTO productDTO, int width, int height);
    QrCode saveQrcode(QRcodeDTO qRcodeDTO, ProductQRDTO productQRDTO, int width, int height);
   // byte[] generatedQr(ProductDTO productDTO, OutputStream outputStream) throws WriterException, IOException;
}
