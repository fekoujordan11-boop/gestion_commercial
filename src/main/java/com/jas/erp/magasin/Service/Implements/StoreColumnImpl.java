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
    public StoreColumn createstcol(StoreColumnDTO storeColumnDTO) {
        StoreColumn stcol = new StoreColumn();

        stcol.setCol_code(generateId());
        stcol.setCol_description(storeColumnDTO.getCol_description());
        Section sec = sectionRepository.findById(storeColumnDTO.getSection()).orElseThrow(EntityNotFoundException::new);
        stcol.setSection(sec);
        return storeColumnRepository.save(stcol);
    }

    @Override
    public StoreColumn updatestcol(StoreColumnDTO storeColumnDTO) {
        StoreColumn stcol = new StoreColumn();

        stcol.setCol_id(storeColumnDTO.getCol_id());
        stcol.setCol_code(generateId());
        stcol.setCol_description(storeColumnDTO.getCol_description());
        Section sec = sectionRepository.findById(storeColumnDTO.getSection()).orElseThrow(EntityNotFoundException::new);
        stcol.setSection(sec);
        return storeColumnRepository.save(stcol);
    }

    @Override
    public void deletestcol(int id) {storeColumnRepository.deleteById(id);}

    public int generateId(){
        int last = storeColumnRepository.lastId() + 1;
        String reference = String.format("%05d", last);
        return Integer.parseInt(reference+"-"+new SimpleDateFormat("yyyyMMdd").format(new Date()));
    }
}
