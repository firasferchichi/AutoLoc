package AutoLoc.mapper;

import AutoLoc.domain.Client;
import AutoLoc.dto.ClientRequestDto;
import AutoLoc.dto.ClientResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // RequestDto -> Entité (création)
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto dto);

    // Entité -> ResponseDto (consultation)
    ClientResponseDto toResponseDto(Client client);
}
