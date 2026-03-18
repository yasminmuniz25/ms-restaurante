package br.com.yasminmuniz25.ms_restaurante.repositories;

import br.com.yasminmuniz25.ms_restaurante.entities.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestauranteRepository extends JpaRepository<Restaurante, Long> {

}
