package base_package.service;

import base_package.service.exception.VisitorNotFoundException;
import jakarta.transaction.Transactional;
import base_package.model.Visitor;
import base_package.model.dto.VisitorCreateDTO;
import base_package.model.dto.VisitorResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import base_package.repository.VisitorRepository;
import org.springframework.data.domain.Pageable;


@RequiredArgsConstructor
@Service
public class VisitorService {
    public final VisitorRepository vRepository;

    public VisitorResponseDTO getById(Long id) {
        Visitor v = vRepository.findById(id).orElseThrow(() ->
                new VisitorNotFoundException("Пользователь не найден"));
        return VisitorMapper.toDto(v);
    }
    public Page<VisitorResponseDTO> findAll(Pageable pageable) {
        return vRepository.findAll(pageable).map(VisitorMapper::toDto);
    }

    @Transactional
    public VisitorResponseDTO createVisitor(VisitorCreateDTO dto){
        Visitor newVisitor = VisitorMapper.toEntity(dto);
        Visitor saved = vRepository.save(newVisitor);
        return VisitorMapper.toDto(saved);
    }

    @Transactional
    public VisitorResponseDTO updateVisitor(Long id, VisitorCreateDTO dto){
        Visitor visitor = vRepository.findById(id).orElseThrow(() ->
                new VisitorNotFoundException("Пользователь не найден"));
        visitor.setName(dto.name());
        visitor.setAge(dto.age());
        return VisitorMapper.toDto(visitor);
    }

    @Transactional
    public int deleteVisitor(Long id) {
        if (!vRepository.existsById(id)) {
            throw new VisitorNotFoundException("Пользователь не найден");
        }
        vRepository.deleteById(id);
        return 1;
    }
}
