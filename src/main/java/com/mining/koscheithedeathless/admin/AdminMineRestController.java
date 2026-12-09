package com.mining.koscheithedeathless.admin;

import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.organization.service.OrganizationService;
import com.mining.koscheithedeathless.organization.dto.OrganizationRequest;
import com.mining.koscheithedeathless.organization.dto.OrganizationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/mines")
@RequiredArgsConstructor
public class AdminMineRestController {

    private final OrganizationService organizationService;

    @GetMapping
    public List<OrganizationResponse> listMines() {
        return organizationService.getAllOrganizations().stream()
                .map(OrganizationResponse::from)
                .toList();
    }

    @GetMapping("/{organizationId}")
    public ResponseEntity<?> getMine(@PathVariable Long organizationId) {
        try {
            Organization organization = organizationService.getOrganizationById(organizationId);
            return ResponseEntity.ok(OrganizationResponse.from(organization));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<?> createMine(@Valid @RequestBody OrganizationRequest request,
                                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return validationError(bindingResult);
        }
        Organization created = organizationService.createOrganization(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrganizationResponse.from(created));
    }

    @PutMapping("/{organization_id}")
    public ResponseEntity<?> updateMine(@PathVariable("organization_id") Long organizationId,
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

    @PostMapping("/{organization_id}/toggle")
    public ResponseEntity<?> toggleStatus(@PathVariable("organization_id") Long organizationId) {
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
        Map<String, String> errors = new java.util.HashMap<>();
        for (FieldError fe : bindingResult.getFieldErrors()) {
            errors.put(fe.getField(), fe.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(Map.of("errors", errors));
    }
}