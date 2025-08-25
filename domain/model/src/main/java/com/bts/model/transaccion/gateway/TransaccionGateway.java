package com.bts.model.transaccion.gateway;

import com.bts.model.common.PageRequests;
import com.bts.model.transaccion.ListTransaccionDTO;
import com.bts.model.transaccion.Transaccion;
import com.bts.model.transaccion.TransaccionFilters;

import java.util.List;

public interface TransaccionGateway {
    ListTransaccionDTO findByFilters(TransaccionFilters filters, PageRequests pageRequests) throws Exception;

    Transaccion save(Transaccion transaccion);

    List<Transaccion> findByClienteIdAndFondoId(String clienteId, String fondoId);
}
