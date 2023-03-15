package com.jas.erp.repositories;

import com.jas.erp.models.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MediaRepository extends JpaRepository<Media,Long> {

   // Optional<Media> findById(Media media);
}
