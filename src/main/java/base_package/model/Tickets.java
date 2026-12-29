package base_package.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Tickets {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name="id_visitor", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Visitor visitor;

    @Column(nullable = false, unique = true)
    private UUID qrKod;

    @Column(nullable = false)
    private boolean active = true;

    public Tickets(){}
    public Tickets(Visitor visitor, UUID qrKod, boolean active) {
        this.visitor = visitor;
        this.qrKod = qrKod;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public Visitor getVisitor() {
        return visitor;
    }

    public UUID getQrKod() {
        return qrKod;
    }

    public boolean isActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setVisitor(Visitor visitor) {
        this.visitor = visitor;
    }

    public void setQrKod(UUID qrKod) {
        this.qrKod = qrKod;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

