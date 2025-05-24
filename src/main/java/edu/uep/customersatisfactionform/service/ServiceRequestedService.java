package edu.uep.customersatisfactionform.service;

import edu.uep.customersatisfactionform.model.ServiceRequested;
import java.util.List;

public interface ServiceRequestedService {
    List<ServiceRequested> getAllServices();
    ServiceRequested getServiceById(Long id);
    ServiceRequested saveService(ServiceRequested service);
    void deleteService(Long id);
}