package base_package.service;

import base_package.model.Visitor;
import base_package.model.dto.VisitorCreateDTO;
import base_package.model.dto.VisitorResponseDTO;

public class VisitorMapper {
    public static VisitorResponseDTO toDto(Visitor v){
        return new VisitorResponseDTO(
                v.getId(),
                v.getName(),
                v.getAge()
        );
    }
    public static Visitor toEntity(VisitorCreateDTO dto) {
        return new Visitor(dto.name(), dto.age());
    }
}
