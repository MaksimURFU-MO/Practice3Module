package service;

import org.springframework.stereotype.Service;
import repository.VisitorRepository;

@Service
public class VisitorService {
    public final VisitorRepository repository;

    public VisitorService(VisitorRepository repository){
        this.repository = repository;
    }

}
