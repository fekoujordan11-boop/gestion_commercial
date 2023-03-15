package com.jas.erp.repositories;

import com.jas.erp.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriesRepo extends JpaRepository<Category,Long> {
    @Query(value = "SELECT * FROM category WHERE cid =:cid",nativeQuery = true)
    Category findByCid(String cid);
}
