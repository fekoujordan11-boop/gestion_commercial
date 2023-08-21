package com.jas.erp.magasin.Service.Implements;


import com.jas.erp.magasin.DTO.StoreColumnDTO;
import com.jas.erp.magasin.Entity.Section;
import com.jas.erp.magasin.Entity.StoreColumn;
import com.jas.erp.magasin.Repository.SectionRepository;
import com.jas.erp.magasin.Repository.StoreColumnRepository;
import com.jas.erp.magasin.Service.StoreColumnService;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class StoreColumnImpl implements StoreColumnService {
    private final StoreColumnRepository storeColumnRepository;
    private final SectionRepository sectionRepository;

    public StoreColumnImpl(StoreColumnRepository storeColumnRepository, SectionRepository sectionRepository) {
        this.storeColumnRepository = storeColumnRepository;
        this.sectionRepository = sectionRepository;
    }


    @Override
    public StoreColumn createsCol(StoreColumnDTO storeColumnDTO, int id) {
        StoreColumn stcol = new StoreColumn();
        Section sec = sectionRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        stcol.setSection(sec);
        stcol.setCodeS(generateId());
        stcol.setDescription(storeColumnDTO.getDescription());
        return storeColumnRepository.save(stcol);
    }

    @Override
    public StoreColumn updatesCol(StoreColumnDTO storeColumnDTO, int colId, int secId) {
        StoreColumn stool = storeColumnRepository.findById(colId).orElseThrow(EntityNotFoundException::new);
        Section sec = sectionRepository.findById(secId).orElseThrow(EntityNotFoundException::new);
        stool.setSection(sec);
        stool.setDescription(storeColumnDTO.getDescription());
        return storeColumnRepository.save(stool);
    }

    @Override
    public void deletesCol(int id) {storeColumnRepository.deleteById(id);}

    public String generateId(){
        int lastID;
        if (storeColumnRepository.lastId() == null){
            lastID = 1;
        }else {
            lastID = storeColumnRepository.lastId() + 1;
        }
        String reference = String.format("%05d", lastID);
        return "COL-"+reference;
    }


}
