package base_package.service;

import base_package.model.Visitor;
import base_package.model.dto.VisitorCreateDTO;
import base_package.model.dto.VisitorDTO;

public class VisitorMapper {
    public static VisitorDTO toDto(Visitor v){
        return new VisitorDTO(
                v.getId(),
                v.getName(),
                v.getAge()
        );
    }
    public static Visitor toEntity(VisitorCreateDTO dto) {
        return new Visitor(dto.name(), dto.age());
    }
}
