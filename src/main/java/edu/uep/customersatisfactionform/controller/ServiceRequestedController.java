package edu.uep.customersatisfactionform.controller;

import edu.uep.customersatisfactionform.model.ServiceRequested;
import edu.uep.customersatisfactionform.service.ServiceRequestedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services-requested")
public class ServiceRequestedController {

    private final ServiceRequestedService serviceRequestedService;

    public ServiceRequestedController(ServiceRequestedService serviceRequestedService) {
        this.serviceRequestedService = serviceRequestedService;
    }

    @GetMapping
    public List<ServiceRequested> getAllServices() {
        return serviceRequestedService.getAllServices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequested> getServiceById(@PathVariable Long id) {
        ServiceRequested service = serviceRequestedService.getServiceById(id);
        return service != null ? ResponseEntity.ok(service) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ServiceRequested createService(@RequestBody ServiceRequested service) {
        return serviceRequestedService.saveService(service);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceRequested> updateService(@PathVariable Long id, @RequestBody ServiceRequested service) {
        ServiceRequested existingService = serviceRequestedService.getServiceById(id);
        if (existingService == null) {
            return ResponseEntity.notFound().build();
        }
        service.setServiceId(id);
        return ResponseEntity.ok(serviceRequestedService.saveService(service));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        serviceRequestedService.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}