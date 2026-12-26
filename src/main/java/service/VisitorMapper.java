package service;

import model.Visitor;
import model.VisitorDTO;

public class VisitorMapper {
    public static VisitorDTO toDto(Visitor v){
        return new VisitorDTO(
                v.getId(),
                v.getName(),
                v.getAge()
        );
    }
    public static Visitor toEntity(VisitorDTO dto){
        Visitor v = new Visitor();
        v.setName(dto.name());
        v.setAge(dto.age());
        return v;
    }


}
