package  com.gestion_commerciale.gestion_magasin.Service.Implements;


import com.gestion_commerciale.gestion_magasin.DTO.StoreColumnDTO;
import com.gestion_commerciale.gestion_magasin.Entity.Section;
import com.gestion_commerciale.gestion_magasin.Entity.StoreColumn;
import com.gestion_commerciale.gestion_magasin.Repository.SectionRepository;
import com.gestion_commerciale.gestion_magasin.Repository.StoreColumnRepository;
import com.gestion_commerciale.gestion_magasin.Service.StoreColumnService;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.math.BigInteger;
import java.util.Random;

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

    public int generateId(){

        Random rand = new Random();
        int rnum = rand.nextInt(100);
        String snum = String.valueOf(rnum);
        BigInteger cg = new BigInteger(snum);
        String cd;
        cd = cg.toString();

        return Integer.parseInt(cd);
    }

    @Override
    public StoreColumn updatestcol(StoreColumnDTO storeColumnDTO) {
        StoreColumn stcol = new StoreColumn();

        stcol.setCol_id(storeColumnDTO.getCol_id());
        stcol.setCol_code(storeColumnDTO.getCol_code());
        stcol.setCol_description(storeColumnDTO.getCol_description());
        Section sec = sectionRepository.findById(storeColumnDTO.getSection()).orElseThrow(EntityNotFoundException::new);
        stcol.setSection(sec);
        return storeColumnRepository.save(stcol);
    }

    @Override
    public void deletestcol(int id) {
        storeColumnRepository.deleteById(id);
    }
}
