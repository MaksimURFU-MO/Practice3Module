package base_package.controller;

import base_package.model.dto.EnterDTO;
import base_package.model.dto.TicketCreateDTO;
import base_package.model.dto.TicketDTO;
import base_package.model.dto.TicketUpdateDTO;
import org.springframework.web.bind.annotation.*;
import base_package.service.TicketService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service){
        this.service = service;
    }

    @PostMapping("/enter/{qrKod}")
    public EnterDTO enter(@PathVariable UUID qrKod){
        return service.enter(qrKod);
    }

    @GetMapping("/visitor/{id}")
    public List<TicketDTO> getAllTicketsByIdVisitor(@PathVariable Long id){
        return service.getAllTicketsByIdVisitor(id);
    }

    @GetMapping
    public List<TicketDTO> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TicketDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PostMapping
    public TicketDTO createTicket(@RequestBody TicketCreateDTO dto){
        return service.createTicket(dto);
    }

    @PutMapping("/{id}")
    public TicketDTO updateTicket(@PathVariable Long id, @RequestBody TicketUpdateDTO dto){
        return service.updateTicket(id,dto);}

    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id){
        service.deleteTicket(id);
    }
}
