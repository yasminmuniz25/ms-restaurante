package br.com.yasminmuniz25.ms_restaurante.service;


import br.com.yasminmuniz25.ms_restaurante.dto.ReservaDTO;
import br.com.yasminmuniz25.ms_restaurante.dto.RestauranteDTO;
import br.com.yasminmuniz25.ms_restaurante.entities.Reserva;
import br.com.yasminmuniz25.ms_restaurante.entities.Restaurante;
import br.com.yasminmuniz25.ms_restaurante.exceptions.DatabaseException;
import br.com.yasminmuniz25.ms_restaurante.exceptions.ResourceNotFoundException;
import br.com.yasminmuniz25.ms_restaurante.repositories.ReservaRepository;
import br.com.yasminmuniz25.ms_restaurante.repositories.RestauranteRepository;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<ReservaDTO> findAllReservas(){
        List<Reserva> reservas= reservaRepository.findAll();
        return reservas.stream().map(ReservaDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public ReservaDTO findReservaById(Long id){
        Reserva reserva = reservaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Recurso não encontrado. ID: "+ id)
        );
        return new ReservaDTO(reserva);
    }

    @Transactional
    public ReservaDTO saveReserva(ReservaDTO reservaDTO){
        try{
            Reserva reserva = new Reserva();
            copyDtoToReserva(reservaDTO, reserva);
            reserva= reservaRepository.save(reserva);
            return new ReservaDTO(reserva);
        } catch (DataIntegrityViolationException e){
            throw new DatabaseException("Nãi foi possível salvar o Produto. Categoria" +
                    "inexistente (ID: "+ reservaDTO.getRestaurante()+")" );
        }
    }

    private void copyDtoToReserva(ReservaDTO reservaDTO, Reserva reserva) {
        reserva.setDataReserva(reservaDTO.getDataReserva());
        reserva.setNomeCliente(reservaDTO.getNomeCliente());
        reserva.setQtdPessoas(reservaDTO.getQtdPessoas());

        //objeto completo gerenciado
        Restaurante restaurante = restauranteRepository
                .getReferenceById(reservaDTO.getRestaurante().getId());

        reserva.setRestaurante(restaurante);
    }

    //NÃO ESTÁ FUNCIONANDO - o throw new não funfa
    @Transactional
    public ReservaDTO updateReserva(Long id, ReservaDTO reservaDTO){

        try{
            Reserva reserva = reservaRepository.getReferenceById(id);
            copyDtoToReserva(reservaDTO, reserva);
            reserva = reservaRepository.save(reserva);
            return new ReservaDTO(reserva);
        }catch (EntityNotFoundException e){
            throw new ResourceNotFoundException("Recurso não encontrado. ID: "+ id);
        }
    }


    //o throw new não executa
    @Transactional
    public void deleteReservaById(Long id){

        if(!reservaRepository.existsById(id)){
            throw new ResourceNotFoundException("Recurso não encontrado. ID" + id);
        }
        reservaRepository.deleteById(id);
    }
}
