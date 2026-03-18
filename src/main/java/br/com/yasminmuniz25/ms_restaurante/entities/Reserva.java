package br.com.yasminmuniz25.ms_restaurante.entities;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.users.GenericRole;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataReserva;

    @Column(nullable = false, length = 100)
    private String nomeCliente;

    @Column(nullable = false)
    private Integer qtdPessoas;

    //relacionamento
    @ManyToOne
    @JoinColumn(name = "restaurante_id", nullable = false)
    private Restaurante restaurante;
}
