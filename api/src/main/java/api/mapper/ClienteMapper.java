package api.mapper;

import api.dto.ClienteDto;
import api.model.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ClienteMapper {
    
    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    ClienteDto toDto(Cliente cliente);

    Cliente toModel(ClienteDto clienteDto);
}