package com.bts.model.transaccion;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ListTransaccionDTO {

    private List<Transaccion> transacciones;
    private Long totalItems;
    private Integer page;

}
