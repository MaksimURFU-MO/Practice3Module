package base_package.controller;

import base_package.model.dto.VisitorCreateDTO;
import base_package.model.dto.VisitorResponseDTO;
import base_package.service.VisitorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping(path = "/api/v1/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService service;

    @GetMapping("/{id}")
    public ResponseEntity<VisitorResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<VisitorResponseDTO>> findAll(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @PostMapping
    public ResponseEntity<VisitorResponseDTO> createVisitor(@Valid @RequestBody VisitorCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createVisitor(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VisitorResponseDTO> updateVisitor(@PathVariable Long id, @Valid @RequestBody VisitorCreateDTO dto) {
        return ResponseEntity.ok(service.updateVisitor(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Integer> deleteTicket(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteVisitor(id));
    }
}