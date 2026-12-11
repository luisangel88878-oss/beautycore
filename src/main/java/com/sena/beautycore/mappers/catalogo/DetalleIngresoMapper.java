package com.sena.beautycore.mappers.catalogo;



import com.sena.beautycore.dtos.catalogo.DetalleIngresoDto;
import com.sena.beautycore.models.catalogo.DetalleIngreso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface DetalleIngresoMapper {

      // De DetalleIngreso a DetalleIngresoDto
    @Mapping(source = "id_Detalle_Ingreso", target = "id")

    @Mapping(source = "cantidad", target = "cantidad")

    DetalleIngresoDto toDto(DetalleIngreso detalleIngreso);

    // De DetalleIngresoDto a DetalleIngreso
    @Mapping(target = "id_Detalle_Ingreso", ignore = true)

    @Mapping(source = "cantidad", target = "cantidad")

    DetalleIngreso toEntidad(DetalleIngresoDto detalleIngresoDto);
}
