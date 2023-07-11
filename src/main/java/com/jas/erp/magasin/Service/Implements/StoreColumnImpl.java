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
    public StoreColumn createsCol(StoreColumnDTO storeColumnDTO) {
        StoreColumn stcol = new StoreColumn();

        stcol.setCodeS(generateId());
        stcol.setDescription(storeColumnDTO.getDescription());
        Section sec = sectionRepository.findById(storeColumnDTO.getSection()).orElseThrow(EntityNotFoundException::new);
        stcol.setSection(sec);
        return storeColumnRepository.save(stcol);
    }

    @Override
    public StoreColumn updatesCol(StoreColumnDTO storeColumnDTO) {
        StoreColumn stool = new StoreColumn();

        stool.setId(storeColumnDTO.getId());
        stool.setCodeS(generateId());
        stool.setDescription(storeColumnDTO.getDescription());
        Section sec = sectionRepository.findById(storeColumnDTO.getSection()).orElseThrow(EntityNotFoundException::new);
        stool.setSection(sec);
        return storeColumnRepository.save(stool);
    }

    @Override
    public void deletesCol(int id) {storeColumnRepository.deleteById(id);}

    public int generateId(){
        int lastID;
        if (storeColumnRepository.lastId() == null){
            lastID = 1;
        }else {
            lastID = storeColumnRepository.lastId() + 1;
        }
        String reference = String.format("%05d", lastID);
        return Integer.parseInt(reference);
    }


}
