package repository;

import model.Tickets;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TicketsRepository extends JpaRepository<Tickets, Long> {
    public Optional<Tickets> findByQrKod(UUID qrKod);
}
