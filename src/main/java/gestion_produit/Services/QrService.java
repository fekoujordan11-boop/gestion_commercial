package gestion_produit.Services;

import gestion_produit.DTOS.ProductQRDTO;
import gestion_produit.DTOS.QRcodeDTO;
import gestion_produit.Models.QrCode;


public interface QrService {
    byte[] generateQR(ProductQRDTO productDTO, int width, int height);
    QrCode saveQrcode(QRcodeDTO qRcodeDTO, ProductQRDTO productQRDTO, int width, int height);
   // byte[] generatedQr(ProductDTO productDTO, OutputStream outputStream) throws WriterException, IOException;
}
