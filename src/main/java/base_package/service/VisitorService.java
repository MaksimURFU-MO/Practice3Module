package base_package.service;

import base_package.service.exception.VisitorNotFoundException;
import jakarta.transaction.Transactional;
import base_package.model.Visitor;
import base_package.model.dto.VisitorCreateDTO;
import base_package.model.dto.VisitorDTO;
import org.springframework.stereotype.Service;
import base_package.repository.VisitorRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VisitorService {
    public final VisitorRepository vRepository;

    public VisitorService(VisitorRepository repository){
        this.vRepository = repository;
    }

    public VisitorDTO getById(Long id) {
        Optional<Visitor> opt = vRepository.findById(id);
        if (opt.isEmpty()) {
            throw new VisitorNotFoundException("Пользователь не найден");
        }
        Visitor v = opt.get();
        return VisitorMapper.toDto(v);
    }
    public List<VisitorDTO> findAll(){
        List<Visitor> visitorList = vRepository.findAll();
        List<VisitorDTO> visitorDtoList = new ArrayList<>();
        for(Visitor visitor : visitorList){
            visitorDtoList.add(VisitorMapper.toDto(visitor));
        }
        return visitorDtoList;
    }

    @Transactional
    public VisitorDTO createVisitor(VisitorCreateDTO dto){
        Visitor newVisitor = VisitorMapper.toEntity(dto);
        Visitor saved = vRepository.save(newVisitor);
        return VisitorMapper.toDto(saved);
    }

    @Transactional
    public VisitorDTO updateVisitor(Long id, VisitorCreateDTO dto){
        Optional<Visitor> optVisitor = vRepository.findById(id);
        if(optVisitor.isEmpty()){
            throw new VisitorNotFoundException("Пользователь не найден");
        }
        Visitor visitor = optVisitor.get();
        visitor.setName(dto.name());
        visitor.setAge(dto.age());
        Visitor updated = vRepository.save(visitor);
        return VisitorMapper.toDto(updated);
    }

    @Transactional
    public void deleteVisitor(Long id) {
        if (!vRepository.existsById(id)) {
            throw new VisitorNotFoundException("Пользователь не найден");
        }
        vRepository.deleteById(id);
    }
}
