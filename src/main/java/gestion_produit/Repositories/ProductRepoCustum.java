package gestion_produit.Repositories;

import gestion_produit.DTOS.SearchContext;
import gestion_produit.Models.Product;;

import java.util.List;

public interface ProductRepoCustum {

    List<Product>FindSimilarProd(String mark);
    List<Product>Search(String mark,String designation,String reference);
    List<Product>SearchBySearchcontext(SearchContext searchContext);
}
