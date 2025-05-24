package edu.uep.customersatisfactionform.service;

import edu.uep.customersatisfactionform.model.Response;
import java.util.List;

public interface ResponseService {
    List<Response> getAllResponses();
    Response getResponseById(Long id);
    Response saveResponse(Response response);
    void deleteResponse(Long id);
}