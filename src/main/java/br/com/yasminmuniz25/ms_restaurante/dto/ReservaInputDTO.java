package br.com.yasminmuniz25.ms_restaurante.dto;

import java.time.LocalDate;

public class ReservaInputDTO {
    private LocalDate dataReserva;
    private String nomeCliente;
    private Integer qtdPessoas;

    public ReservaInputDTO(){}

    public ReservaInputDTO(LocalDate dataReserva, String nomeCliente, Integer qtdPessoas) {
        this.dataReserva = dataReserva;
        this.nomeCliente = nomeCliente;
        this.qtdPessoas = qtdPessoas;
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
