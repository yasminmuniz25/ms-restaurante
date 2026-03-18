package br.com.yasminmuniz25.ms_restaurante.dto;


import br.com.yasminmuniz25.ms_restaurante.entities.Reserva;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLInsert;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ReservaDTO {
    private Long id;

    @Future(message = "O campo data tem que ser maior que a data atual.")
    @NotNull(message = "A data de reserva é obrigatória")
    private LocalDate dataReserva;

    @NotBlank(message = "Campo nome é requerido")
    private String nomeCliente;

    @NotNull(message = "Campo quantidade de pessoas não pode ser nulo")
    @Min(value = 1, message = "A quantidade tem que ser no mínimo 1")
    private Integer qtdPessoas;

//    @NotNull(message = "O ID do restaurante é obrigatório")
//    private Long restauranteId;
    @NotNull(message = "O ID do restaurante é obrigatório")
    private RestauranteDTO restaurante;

    public ReservaDTO(Reserva reserva){
        id = reserva.getId();
        dataReserva= reserva.getDataReserva();
        nomeCliente= reserva.getNomeCliente();
        qtdPessoas = reserva.getQtdPessoas();

        // Se a entidade tiver o restaurante, pegamos o ID dele
//        if(reserva.getRestaurante() != null){
//            restaurante = reserva.getRestaurante().getId();
//        }
        restaurante = new RestauranteDTO(reserva.getRestaurante());
    }



}
