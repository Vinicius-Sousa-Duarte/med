package com.alura.med.domain.consulta;

import java.time.LocalDateTime;
import java.util.UUID;

public class Consulta{

    private String crmMedico;

    private String cpfPaciente;

    private UUID uuidAtendente;

    private LocalDateTime dataHora;

    private StatusConsulta statusConsulta;
}
