package com.jas.erp.repositories;

import com.jas.erp.dto.SearchContext;
import com.jas.erp.models.Product;;

import java.util.List;

public interface ProductRepoCustum {

    List<Product>FindSimilarProd(String mark);
    List<Product>Search(String mark,String designation,String reference);
    List<Product>SearchBySearchcontext(SearchContext searchContext);
}
