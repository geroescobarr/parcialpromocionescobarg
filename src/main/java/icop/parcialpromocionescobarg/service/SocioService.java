package icop.parcialpromocionescobarg.service;

import icop.parcialpromocionescobarg.dto.RequestSocioDto;
import icop.parcialpromocionescobarg.dto.ResponseSocioDto;

import java.util.List;

public interface SocioService {

    List<ResponseSocioDto> listar();

    ResponseSocioDto buscarPorId(Long id);

    ResponseSocioDto registrar(RequestSocioDto dto);

    void eliminar(Long id);
}
