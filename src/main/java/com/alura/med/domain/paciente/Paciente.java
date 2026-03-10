package com.alura.med.domain.paciente;

import com.alura.med.domain.endereco.Endereco;

import java.time.LocalDate;

public class Paciente {

    private String cpf;

    private String nome;

    private LocalDate dataNascimento;

    private Integer idade;

    private Endereco endereco;

    private String email;

}
