package icop.parcialpromocionescobarg.mapper;

import icop.parcialpromocionescobarg.dto.RequestPrestamoDto;
import icop.parcialpromocionescobarg.dto.ResponsePrestamoDto;
import icop.parcialpromocionescobarg.entity.Prestamo;
import icop.parcialpromocionescobarg.entity.Socio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrestamoMapper {

    private final SocioMapper socioMapper;

    public Prestamo toEntity(RequestPrestamoDto dto, Socio socio) {
        Prestamo prestamo = new Prestamo();
        prestamo.setTituloLibro(dto.getTituloLibro());
        prestamo.setFechaPrestamo(dto.getFechaPrestamo());
        prestamo.setDevuelto(false);
        prestamo.setSocio(socio);
        return prestamo;
    }

    public ResponsePrestamoDto toDto(Prestamo prestamo) {
        return new ResponsePrestamoDto(
                prestamo.getId(),
                prestamo.getTituloLibro(),
                prestamo.getFechaPrestamo(),
                prestamo.isDevuelto(),
                socioMapper.nombreCompleto(prestamo.getSocio())
        );
    }
}
