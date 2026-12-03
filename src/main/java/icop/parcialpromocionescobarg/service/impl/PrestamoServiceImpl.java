package icop.parcialpromocionescobarg.service.impl;

import icop.parcialpromocionescobarg.dto.RequestPrestamoDto;
import icop.parcialpromocionescobarg.dto.ResponsePrestamoDto;
import icop.parcialpromocionescobarg.entity.Prestamo;
import icop.parcialpromocionescobarg.entity.Socio;
import icop.parcialpromocionescobarg.exception.RecursoNoEncontradoException;
import icop.parcialpromocionescobarg.exception.ReglaNegocioException;
import icop.parcialpromocionescobarg.mapper.PrestamoMapper;
import icop.parcialpromocionescobarg.repository.PrestamoRepository;
import icop.parcialpromocionescobarg.repository.SocioRepository;
import icop.parcialpromocionescobarg.service.PrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final SocioRepository socioRepository;
    private final PrestamoMapper prestamoMapper;

    @Override
    @Transactional
    public ResponsePrestamoDto registrar(RequestPrestamoDto dto) {
        Socio socio = obtenerSocio(dto.getSocioId());

        if (prestamoRepository.existsByTituloLibroAndDevueltoFalse(dto.getTituloLibro())) {
            throw new ReglaNegocioException("El libro " + dto.getTituloLibro() + " ya se encuentra prestado");
        }

        Prestamo prestamo = prestamoMapper.toEntity(dto, socio);
        socio.getPrestamos().add(prestamo);
        Prestamo guardado = prestamoRepository.save(prestamo);
        return prestamoMapper.toDto(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponsePrestamoDto> listarPorSocio(Long socioId) {
        Socio socio = obtenerSocio(socioId);
        return socio.getPrestamos().stream()
                .map(prestamoMapper::toDto)
                .toList();
    }

    private Socio obtenerSocio(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Socio no encontrado con id: " + id));
    }
}
