package edu.uep.customersatisfactionform.service.impl;

import edu.uep.customersatisfactionform.model.Response;
import edu.uep.customersatisfactionform.repository.ResponseRepository;
import edu.uep.customersatisfactionform.service.ResponseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResponseServiceImpl implements ResponseService {

    private final ResponseRepository responseRepository;

    public ResponseServiceImpl(ResponseRepository responseRepository) {
        this.responseRepository = responseRepository;
    }

    @Override
    public List<Response> getAllResponses() {
        return responseRepository.findAll();
    }

    @Override
    public Response getResponseById(Long id) {
        Optional<Response> response = responseRepository.findById(id);
        return response.orElse(null);
    }

    @Override
    public Response saveResponse(Response response) {
        return responseRepository.save(response);
    }

    @Override
    public void deleteResponse(Long id) {
        responseRepository.deleteById(id);
    }
}