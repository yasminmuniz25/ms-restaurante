package br.com.yasminmuniz25.ms_restaurante.controller;

import br.com.yasminmuniz25.ms_restaurante.dto.ReservaDTO;
import br.com.yasminmuniz25.ms_restaurante.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController //definição
@RequestMapping("/reserva") //mapeammento da requisição
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

//    forçando erro 500 p testes
//    @Profile("test")
//    @GetMapping("/--demo/500)
//    public String force500(){
//          throw new RuntineException("Erro 500 forçado para demonstração");
//          }

    @GetMapping
    public ResponseEntity<List<ReservaDTO>> getAllReservas(){
        List<ReservaDTO> list = reservaService.findAllReservas();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> getReservaById(@PathVariable Long id){

        ReservaDTO reservaDTO = reservaService.findReservaById(id);
        return ResponseEntity.ok(reservaDTO);
    }

    @PostMapping
    public ResponseEntity<ReservaDTO> createReserva(@RequestBody @Valid ReservaDTO reservaDTO){
        reservaDTO = reservaService.saveReserva(reservaDTO);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(reservaDTO.getId())
                .toUri();
        return ResponseEntity.created(uri).body(reservaDTO);
        //ResponseEntity.created(uri) -> cria uma resposta HTTP com o status 201 Created e o
        //cabeçalho Location definido para a URI do novo recurso
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaDTO> updateReserva(@PathVariable Long id,
                                                    @RequestBody @Valid ReservaDTO reservaDTO){

        reservaDTO = reservaService.updateReserva(id, reservaDTO);
        return ResponseEntity.ok(reservaDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReserva(@PathVariable Long id){

        reservaService.deleteReservaById(id);
        return ResponseEntity.noContent().build();
    }
}
