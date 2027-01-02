package base_package.service;

import base_package.model.dto.TicketCreateDTO;
import base_package.model.dto.TicketResponseDTO;
import base_package.model.Tickets;
import base_package.model.Visitor;

import java.util.UUID;

public class TicketMapper {
    public static TicketResponseDTO toDTO(Tickets t){
        return new TicketResponseDTO(
                t.getId(),
                t.getQrKod(),
                t.isActive(),
                t.getVisitor().getId()
        );
    }

    public static Tickets toEntity(TicketCreateDTO dto, Visitor visitor){
        UUID qrKod = UUID.randomUUID();
        return new Tickets(visitor,qrKod,true);
    }
}
