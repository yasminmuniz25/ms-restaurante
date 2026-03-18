package br.com.yasminmuniz25.ms_restaurante.repositories;

import br.com.yasminmuniz25.ms_restaurante.entities.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

}
