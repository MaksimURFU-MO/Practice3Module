package controller;

import model.Visitor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.VisitorService;

@RestController
@RequestMapping(path = "api/visitors")
public class VisitorController {

    public final VisitorService service;

    public VisitorController(VisitorService service){
        this.service = service;
    }

}
