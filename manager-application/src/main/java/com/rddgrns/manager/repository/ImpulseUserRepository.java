package com.rddgrns.manager.repository;

import com.rddgrns.manager.entity.ImpulseUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ImpulseUserRepository extends CrudRepository<ImpulseUser, Integer> {

    Optional<ImpulseUser> findByUsername(String username);

}
