package icop.parcialpromocionescobarg.service;

import icop.parcialpromocionescobarg.dto.RequestPrestamoDto;
import icop.parcialpromocionescobarg.dto.ResponsePrestamoDto;

import java.util.List;

public interface PrestamoService {

    ResponsePrestamoDto registrar(RequestPrestamoDto dto);

    List<ResponsePrestamoDto> listarPorSocio(Long socioId);
}
