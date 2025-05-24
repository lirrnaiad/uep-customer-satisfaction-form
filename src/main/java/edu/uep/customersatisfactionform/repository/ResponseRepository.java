package edu.uep.customersatisfactionform.repository;

import edu.uep.customersatisfactionform.model.Response;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponseRepository extends JpaRepository<Response, Long> {
}