package edu.uep.customersatisfactionform.service.impl;

import edu.uep.customersatisfactionform.model.ServiceRequested;
import edu.uep.customersatisfactionform.repository.ServiceRequestedRepository;
import edu.uep.customersatisfactionform.service.ServiceRequestedService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceRequestedServiceImpl implements ServiceRequestedService {

    private final ServiceRequestedRepository serviceRequestedRepository;

    public ServiceRequestedServiceImpl(ServiceRequestedRepository serviceRequestedRepository) {
        this.serviceRequestedRepository = serviceRequestedRepository;
    }

    @Override
    public List<ServiceRequested> getAllServices() {
        return serviceRequestedRepository.findAll();
    }

    @Override
    public ServiceRequested getServiceById(Long id) {
        Optional<ServiceRequested> service = serviceRequestedRepository.findById(id);
        return service.orElse(null);
    }

    @Override
    public ServiceRequested saveService(ServiceRequested service) {
        if (service.getFeedbackEntry() == null) {
            throw new IllegalArgumentException("FeedbackEntry cannot be null");
        }
        return serviceRequestedRepository.save(service);
    }

    @Override
    public void deleteService(Long id) {
        serviceRequestedRepository.deleteById(id);
    }
}