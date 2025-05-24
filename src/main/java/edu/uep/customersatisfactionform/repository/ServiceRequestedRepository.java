package edu.uep.customersatisfactionform.repository;

import edu.uep.customersatisfactionform.model.ServiceRequested;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRequestedRepository extends JpaRepository<ServiceRequested, Long> {
}