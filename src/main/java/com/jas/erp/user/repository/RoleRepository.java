package com.jas.erp.user.repository;


import com.jas.erp.user.model.Roles;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends CrudRepository<Roles, Long> {

    Roles findAllById(Long id);

    Optional<Roles> findById(Long roleId);

//    Optional<Role> findById(Long roleId);
}
