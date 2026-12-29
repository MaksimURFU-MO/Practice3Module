package base_package.service;

import base_package.model.dto.EnterDTO;
import base_package.model.dto.TicketCreateDTO;
import base_package.model.dto.TicketDTO;
import base_package.model.dto.TicketUpdateDTO;
import base_package.service.exception.InvalidQrKodException;
import base_package.service.exception.TicketNotFoundException;
import base_package.service.exception.VisitorNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import base_package.model.*;
import org.springframework.stereotype.Service;
import base_package.repository.TicketsRepository;
import base_package.repository.VisitorRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TicketService {
    public final TicketsRepository tRepository;
    public final VisitorRepository vRepository;

    TicketService(TicketsRepository tRepository, VisitorRepository vRepository) {
        this.tRepository = tRepository;
        this.vRepository = vRepository;
    }

    @Transactional
    public EnterDTO enter(UUID qrKod){
        Optional<Tickets> opt = tRepository.findByQrKod(qrKod);
        if(opt.isEmpty()){
            throw new TicketNotFoundException("Билет не найден");
        }
        Tickets ticket = opt.get();
        if(!ticket.isActive()){
            throw new InvalidQrKodException("Билет неактивен");
        }
        ticket.setActive(false);
        tRepository.save(ticket);
        Visitor v = ticket.getVisitor();
        Tickets newTicket = createNewTicket(v);
        return new EnterDTO(v.getName(),newTicket.getQrKod());
    }

    private Tickets createNewTicket(Visitor v){
        UUID generateTicket = UUID.randomUUID();
        Tickets newTicket = new Tickets(v,generateTicket, true);
        return tRepository.save(newTicket);
    }

    @Transactional(readOnly = true)
    public List<TicketDTO> getAllTicketsByIdVisitor(Long id){
        Optional<Visitor> opt = vRepository.findById(id);
        if(opt.isEmpty()){
            throw new VisitorNotFoundException("Пользователь не найден");
        }
        Visitor visitor = opt.get();
        List<Tickets> allTickets = visitor.getTicketsArray();
        List<TicketDTO> allTicketsDto = new ArrayList<>();
        for(Tickets t : allTickets){
            allTicketsDto.add(TicketMapper.toDTO(t));
        }
        return allTicketsDto;
    }

    public List<TicketDTO> findAll(){
        List<Tickets> ticketsList = tRepository.findAll();
        List<TicketDTO> ticketsDtoList = new ArrayList<>();
        for(Tickets t : ticketsList){
            ticketsDtoList.add(TicketMapper.toDTO(t));
        }
        return ticketsDtoList;
    }

    public TicketDTO getById(Long id){
        Optional<Tickets> opt = tRepository.findById(id);
        if(opt.isEmpty()){
            throw new TicketNotFoundException("Билет не найден");
        }
        Tickets ticket = opt.get();
        return TicketMapper.toDTO(ticket);
    }

    @Transactional
    public TicketDTO createTicket(TicketCreateDTO dto){
        Optional<Visitor> opt = vRepository.findById(dto.idVisitor());
        if(opt.isEmpty()){
            throw new VisitorNotFoundException("Пользователь не найден");
        }
        Visitor visitor = opt.get();
        Tickets newTicket = TicketMapper.toEntity(dto,visitor);
        Tickets saved = tRepository.save(newTicket);
        return TicketMapper.toDTO(saved);
    }

    @Transactional
    public TicketDTO updateTicket(Long id, TicketUpdateDTO dto){
        Optional<Tickets> opt = tRepository.findById(id);
        if(opt.isEmpty()){
            throw new TicketNotFoundException("Билет не найден");
        }
        Tickets newTicket = opt.get();
        newTicket.setActive(dto.active());
        Tickets updated = tRepository.save(newTicket);
        return TicketMapper.toDTO(updated);
    }

    @Transactional
    public void deleteTicket(Long id){
        if(!tRepository.existsById(id)){
            throw new TicketNotFoundException("Билет не найден");
        }
        tRepository.deleteById(id);
    }
}

