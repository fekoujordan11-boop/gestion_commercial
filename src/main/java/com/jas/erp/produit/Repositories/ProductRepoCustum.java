package com.jas.erp.produit.Repositories;

import com.jas.erp.produit.DTOS.SearchContext;
import com.jas.erp.produit.Models.Product;;

import java.util.List;

public interface ProductRepoCustum {

    List<Product>FindSimilarProd(String mark);
    List<Product>Search(String mark,String designation,String reference);
    List<Product>SearchBySearchcontext(SearchContext searchContext);
}
