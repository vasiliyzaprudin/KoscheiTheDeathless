package com.mining.koscheithedeathless.organization.controller;

import com.mining.koscheithedeathless.organization.dto.OrganizationRequest;
import com.mining.koscheithedeathless.organization.dto.OrganizationResponse;
import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.repository.OrganizationRepository;
import com.mining.koscheithedeathless.organization.service.OrganizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationRepository organizationRepository;
    private final OrganizationService organizationService;

    @GetMapping
    public List<OrganizationResponse> getAll() {
        return organizationRepository.findAll().stream()
                .map(OrganizationResponse::from)
                .collect(Collectors.toList());
    }

    @GetMapping("/{organizationId}")
    public ResponseEntity<?> getById(@PathVariable Long organizationId) {
        try {
            Organization organization = organizationService.getOrganizationById(organizationId);
            return ResponseEntity.ok(OrganizationResponse.from(organization));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody OrganizationRequest request,
                                    BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return validationError(bindingResult);
        }
        Organization created = organizationService.createOrganization(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrganizationResponse.from(created));
    }

    @PutMapping("/{organizationId}")
    public ResponseEntity<?> update(@PathVariable Long organizationId,
                                    @Valid @RequestBody OrganizationRequest request,
                                    BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return validationError(bindingResult);
        }
        try {
            Organization updated = organizationService.updateOrganization(organizationId, request);
            return ResponseEntity.ok(OrganizationResponse.from(updated));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{organizationId}/toggle")
    public ResponseEntity<?> toggleStatus(@PathVariable Long organizationId) {
        try {
            organizationService.toggleOrganizationStatus(organizationId);
            Organization organization = organizationService.getOrganizationById(organizationId);
            return ResponseEntity.ok(OrganizationResponse.from(organization));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    private ResponseEntity<?> validationError(BindingResult bindingResult) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError fe : bindingResult.getFieldErrors()) {
            errors.put(fe.getField(), fe.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(Map.of("errors", errors));
    }
}