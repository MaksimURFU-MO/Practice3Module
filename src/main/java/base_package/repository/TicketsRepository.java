package base_package.repository;

import base_package.model.Tickets;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface TicketsRepository extends JpaRepository<Tickets, Long> {

    @Query("SELECT t FROM Tickets t WHERE t.qrKod = :qrKod")
    Optional<Tickets> findByQrKod(@Param("qrKod") UUID qrKod);
}
