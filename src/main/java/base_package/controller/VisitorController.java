package base_package.controller;

import base_package.model.dto.VisitorCreateDTO;
import base_package.model.dto.VisitorDTO;
import org.springframework.web.bind.annotation.*;
import base_package.service.VisitorService;
import java.util.List;

@RestController
@RequestMapping(path = "/api/visitors")
public class VisitorController {

    public final VisitorService service;

    public VisitorController(VisitorService service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public VisitorDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @GetMapping
    public List<VisitorDTO> findAll(){
        return service.findAll();
    }

    @PostMapping
    public VisitorDTO createVisitor(@RequestBody VisitorCreateDTO dto){
        return service.createVisitor(dto);
    }

    @PutMapping("/{id}")
    public VisitorDTO updateVisitor(@PathVariable Long id, @RequestBody VisitorCreateDTO dto){
        return service.updateVisitor(id,dto);
    }

    @DeleteMapping("/{id}")
    public void deleteVisitor(@PathVariable Long id){
        service.deleteVisitor(id);
    }
}
