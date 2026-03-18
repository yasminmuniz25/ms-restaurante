package br.com.yasminmuniz25.ms_restaurante.dto;

import br.com.yasminmuniz25.ms_restaurante.entities.Reserva;

import java.time.LocalDate;
import java.util.List;

public class ReservaResponseDTO {
    private Long id;
    private LocalDate dataReserva;
    private String nomeCliente;
    private Integer qtdPessoas;

    public ReservaResponseDTO(Long id, LocalDate dataReserva, String nomeCliente, Integer qtdPessoas) {
        this.id = id;
        this.dataReserva = dataReserva;
        this.nomeCliente = nomeCliente;
        this.qtdPessoas = qtdPessoas;
    }

    public static List<ReservaResponseDTO> createMock(){
        return List.of(
        new ReservaResponseDTO(1L, LocalDate.of(2026,5,1), "Junior", 4),
        new ReservaResponseDTO(2L, LocalDate.of(2026,5,2), "Sabrina", 3),
        new ReservaResponseDTO(3L, LocalDate.of(2026,5,3), "Loui", 4)
    );
    }

    //getters

    public Long getId() {
        return id;
    }

    public LocalDate getDataReserva() {
        return dataReserva;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public Integer getQtdPessoas() {
        return qtdPessoas;
    }
}
