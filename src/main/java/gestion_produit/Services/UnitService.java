package gestion_produit.Services;

import gestion_produit.DTOS.UnitDTO;
import gestion_produit.Models.Unit;
public interface UnitService {

    Unit createunit(UnitDTO unitDTO);
}
