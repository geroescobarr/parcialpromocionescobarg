package icop.parcialpromocionescobarg.service.impl;

import icop.parcialpromocionescobarg.dto.RequestSocioDto;
import icop.parcialpromocionescobarg.dto.ResponseSocioDto;
import icop.parcialpromocionescobarg.entity.Socio;
import icop.parcialpromocionescobarg.exception.RecursoNoEncontradoException;
import icop.parcialpromocionescobarg.exception.ReglaNegocioException;
import icop.parcialpromocionescobarg.mapper.SocioMapper;
import icop.parcialpromocionescobarg.repository.SocioRepository;
import icop.parcialpromocionescobarg.service.SocioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocioServiceImpl implements SocioService {

    private final SocioRepository socioRepository;
    private final SocioMapper socioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ResponseSocioDto> listar() {
        return socioRepository.findAll(Sort.by("id")).stream()
                .map(socioMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseSocioDto buscarPorId(Long id) {
        return socioMapper.toDto(obtenerSocio(id));
    }

    @Override
    @Transactional
    public ResponseSocioDto registrar(RequestSocioDto dto) {
        if (socioRepository.existsByDni(dto.getDni())) {
            throw new ReglaNegocioException("Ya existe un socio con el DNI: " + dto.getDni());
        }
        Socio guardado = socioRepository.save(socioMapper.toEntity(dto));
        return socioMapper.toDto(guardado);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Socio socio = obtenerSocio(id);
        if (!socio.getPrestamos().isEmpty()) {
            throw new ReglaNegocioException(
                    "No se puede eliminar el socio con id: " + id + " porque tiene préstamos asociados");
        }
        socioRepository.delete(socio);
    }

    private Socio obtenerSocio(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Socio no encontrado con id: " + id));
    }
}
