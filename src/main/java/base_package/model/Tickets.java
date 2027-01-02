package base_package.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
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

    public Tickets(Visitor visitor, UUID qrKod, boolean active) {
        this.visitor = visitor;
        this.qrKod = qrKod;
        this.active = active;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || !(o instanceof Tickets)) return false;
        Tickets t = (Tickets) o;
        return Objects.equals(qrKod, t.qrKod);
    }

    @Override
    public int hashCode(){
        return Objects.hash(qrKod);
    }
}

