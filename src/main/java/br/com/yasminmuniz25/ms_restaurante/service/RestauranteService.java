package br.com.yasminmuniz25.ms_restaurante.service;

import br.com.yasminmuniz25.ms_restaurante.dto.RestauranteDTO;
import br.com.yasminmuniz25.ms_restaurante.entities.Reserva;
import br.com.yasminmuniz25.ms_restaurante.entities.Restaurante;
import br.com.yasminmuniz25.ms_restaurante.exceptions.DatabaseException;
import br.com.yasminmuniz25.ms_restaurante.exceptions.ResourceNotFoundException;
import br.com.yasminmuniz25.ms_restaurante.repositories.RestauranteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestauranteService {
    @Autowired
    private RestauranteRepository restauranteRepository;

    @Transactional(readOnly = true)
    public List<RestauranteDTO> findAllRestaurantes(){
        return restauranteRepository.findAll().stream().map(RestauranteDTO::new).toList();
    }

    @Transactional(readOnly = true)
    public RestauranteDTO findRestauranteById(Long id){
        Restaurante restaurante = restauranteRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Restaurante não encontrado. ID: "+ id));

        return new RestauranteDTO(restaurante);
    }

    @Transactional
    public RestauranteDTO saveRestaurante(RestauranteDTO inputDTO){
//        Restaurante restaurante = new Restaurante();
//        restaurante.setNome(dto.getNome());
//        restaurante.setEndereco(dto.getEndereco());
//        restaurante.setCidade(dto.getCidade());
//        restaurante.setUf(dto.getUf());
//        restaurante = restauranteRepository.save(restaurante);
//        return new RestauranteDTO(restaurante);
        Restaurante restaurante = new Restaurante();
        copyDtoToRestaurante(inputDTO, restaurante);
        restaurante = restauranteRepository.save(restaurante);
        return new RestauranteDTO(restaurante);

    }
    private void copyDtoToRestaurante(RestauranteDTO inputDTO, Restaurante restaurante){
        restaurante.setNome(inputDTO.getNome());
        restaurante.setEndereco(inputDTO.getEndereco());
       restaurante.setCidade(inputDTO.getCidade());
        restaurante.setUf(inputDTO.getUf());
    }

    @Transactional
    public RestauranteDTO updateRestaurante(Long id, RestauranteDTO inputDto){
        try{
            Restaurante restaurante= restauranteRepository.getReferenceById(id);
            copyDtoToRestaurante(inputDto, restaurante);
            restaurante = restauranteRepository.save(restaurante);
            return new RestauranteDTO(restaurante);
        }catch (EntityNotFoundException ex){
            throw new ResourceNotFoundException("Recurso não encontrado. ID: "+ id);
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void deleteCategoriaById(Long id){
        if(!restauranteRepository.existsById(id)){
            throw new ResourceNotFoundException("Recurso não encontrado. ID: "+ id);
        }
        try{
            restauranteRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException("Não foi possível excluir o restaurante. "+
                    "Existem reservas associados a ela");
        }
    }

}
