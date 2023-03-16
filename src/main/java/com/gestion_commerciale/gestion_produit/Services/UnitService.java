package com.gestion_commerciale.gestion_produit.Services;

import com.gestion_commerciale.gestion_produit.DTOS.UnitDTO;
import com.gestion_commerciale.gestion_produit.Models.Unit;
public interface UnitService {

    Unit createunit(UnitDTO unitDTO);
}
