package com.ppe._2.Repository;

import com.ppe._2.Models.Validation;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ValidationRepository extends CrudRepository <Validation, Integer> {

    Optional<Validation> findByCode(String code);
}
