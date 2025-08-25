package com.bts.model.notificacion;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Notificacion {

    private String notificacionId;

    private String clienteId;

    private String tipo;

    private String fondoId;
}