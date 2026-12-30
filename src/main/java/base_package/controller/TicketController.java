package base_package.controller;

import base_package.model.dto.EnterResponseDTO;
import base_package.model.dto.TicketCreateDTO;
import base_package.model.dto.TicketResponseDTO;
import base_package.model.dto.TicketUpdateDTO;
import base_package.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping(path = "/api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService service;

    @PostMapping("/enter/{qrKod}")
    public ResponseEntity<EnterResponseDTO> enter(@PathVariable UUID qrKod) {
        return ResponseEntity.ok(service.enter(qrKod));
    }

    @GetMapping("/visitor/{id}")
    public ResponseEntity<List<TicketResponseDTO>> getAllTicketsByIdVisitor(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAllTicketsByIdVisitor(id));
    }

    @GetMapping
    public ResponseEntity<Page<TicketResponseDTO>> findAll(
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<TicketResponseDTO> createTicket(@Valid @RequestBody TicketCreateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTicket(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> updateTicket(@PathVariable Long id, @Valid @RequestBody TicketUpdateDTO dto) {
        return ResponseEntity.ok(service.updateTicket(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Integer> deleteTicket(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteTicket(id));
    }
}