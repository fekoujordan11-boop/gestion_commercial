package com.gestion_commerciale.gestion_produit.Repositories;

import com.gestion_commerciale.gestion_produit.DTOS.SearchContext;
import com.gestion_commerciale.gestion_produit.Models.Product;;

import java.util.List;

public interface ProductRepoCustum {

    List<Product>FindSimilarProd(String mark);
    List<Product>Search(String mark,String designation,String reference);
    List<Product>SearchBySearchcontext(SearchContext searchContext);
}
