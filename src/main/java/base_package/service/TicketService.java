package base_package.service;

import base_package.model.dto.EnterResponseDTO;
import base_package.model.dto.TicketCreateDTO;
import base_package.model.dto.TicketResponseDTO;
import base_package.model.dto.TicketUpdateDTO;
import base_package.service.exception.TicketNotFoundException;
import base_package.service.exception.VisitorNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import base_package.model.*;
import org.springframework.stereotype.Service;
import base_package.repository.TicketsRepository;
import base_package.repository.VisitorRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketsRepository tRepository;
    private final VisitorRepository vRepository;

    @Transactional
    public EnterResponseDTO enter(UUID qrKod){
        Tickets ticket = tRepository.findByQrKod(qrKod).orElseThrow(() ->
                new TicketNotFoundException("Билет не найден"));
        if(!ticket.isActive()){
            throw new TicketNotFoundException("Билет неактивен");
        }
        ticket.setActive(false);
        tRepository.save(ticket);
        Visitor v = ticket.getVisitor();
        Tickets newTicket = createNewTicket(v);
        return new EnterResponseDTO(v.getName(),newTicket.getQrKod());
    }

    private Tickets createNewTicket(Visitor v){
        UUID generateTicket = UUID.randomUUID();
        Tickets newTicket = new Tickets(v,generateTicket, true);
        return tRepository.save(newTicket);
    }

    @Transactional(readOnly = true)
    public List<TicketResponseDTO> getAllTicketsByIdVisitor(Long id){
        Visitor visitor = vRepository.findById(id).orElseThrow(() ->
                new VisitorNotFoundException("Пользователь не найден"));
        List<Tickets> allTickets = visitor.getTicketsArray();
        List<TicketResponseDTO> allTicketsDto = new ArrayList<>();
        for(Tickets t : allTickets){
            allTicketsDto.add(TicketMapper.toDTO(t));
        }
        return allTicketsDto;
    }

    public Page<TicketResponseDTO> findAll(Pageable pageable) {
        return tRepository.findAll(pageable).map(TicketMapper::toDTO);
    }

    public TicketResponseDTO getById(Long id){
        Tickets ticket = tRepository.findById(id).orElseThrow(() ->
                new TicketNotFoundException("Билет не найден"));
        return TicketMapper.toDTO(ticket);
    }

    @Transactional
    public TicketResponseDTO createTicket(TicketCreateDTO dto){
        Visitor visitor = vRepository.findById(dto.idVisitor()).orElseThrow(() ->
                new VisitorNotFoundException("Пользователь не найден"));
        Tickets newTicket = TicketMapper.toEntity(dto,visitor);
        Tickets saved = tRepository.save(newTicket);
        return TicketMapper.toDTO(saved);
    }

    @Transactional
    public TicketResponseDTO updateTicket(Long id, TicketUpdateDTO dto){
        Tickets newTicket = tRepository.findById(id).orElseThrow(() ->
                new TicketNotFoundException("Билет не найден"));
        newTicket.setActive(dto.active());
        return TicketMapper.toDTO(newTicket);
    }

    @Transactional
    public int deleteTicket(Long id){
        if(!tRepository.existsById(id)){
            throw new TicketNotFoundException("Билет не найден");
        }
        tRepository.deleteById(id);
        return 1;
    }
}

