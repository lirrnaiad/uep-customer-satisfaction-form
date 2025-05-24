package edu.uep.customersatisfactionform.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class FeedbackEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long entryId;

    private LocalDate dateSubmitted;
    private String divisionOffice;
    private String clientName;
    private String clientType;
    private String address;
    private String telMobile;

    @OneToOne(mappedBy = "feedbackEntry", cascade = CascadeType.ALL)
    @JsonManagedReference
    private ServiceRequested serviceRequested;

    @OneToOne(mappedBy = "feedbackEntry", cascade = CascadeType.ALL)
    private Suggestion suggestion;

    @OneToMany(mappedBy = "feedbackEntry", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Response> responses = new ArrayList<>();

    public void addResponse(Response response) {
        response.setFeedbackEntry(this);
        this.responses.add(response);
    }


    // Getters and setters
    public Long getEntryId() {
        return entryId;
    }

    public void setEntryId(Long entryId) {
        this.entryId = entryId;
    }

    public LocalDate getDateSubmitted() {
        return dateSubmitted;
    }

    public void setDateSubmitted(LocalDate dateSubmitted) {
        this.dateSubmitted = dateSubmitted;
    }

    public String getDivisionOffice() {
        return divisionOffice;
    }

    public void setDivisionOffice(String divisionOffice) {
        this.divisionOffice = divisionOffice;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientType() {
        return clientType;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelMobile() {
        return telMobile;
    }

    public void setTelMobile(String telMobile) {
        this.telMobile = telMobile;
    }

    public ServiceRequested getServiceRequested() { // Updated getter
        return serviceRequested;
    }

    public void setServiceRequested(ServiceRequested serviceRequested) {
        this.serviceRequested = serviceRequested;
    }

    public Suggestion getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(Suggestion suggestion) {
        this.suggestion = suggestion;
    }

    public List<Response> getResponses() {
        return responses;
    }

    public void setResponses(List<Response> responses) {
        this.responses = responses;
    }
}