package api.mapper;

import api.dto.BarbeiroDto;
import api.model.Barbeiro;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BarbeiroMapper {
    
    BarbeiroMapper INSTANCE = Mappers.getMapper(BarbeiroMapper.class);

    BarbeiroDto toDto(Barbeiro barbeiro);

    Barbeiro toModel(BarbeiroDto barbeiroDto);
}