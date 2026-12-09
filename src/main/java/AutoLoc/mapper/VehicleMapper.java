package AutoLoc.mapper;

import AutoLoc.domain.Vehicle;
import AutoLoc.dto.VehicleDTO;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VehicleMapper {

    // DTO (reçu de l'extérieur) -> Entité (pour la base de données)
    Vehicle toEntity(VehicleDTO dto);

    // Entité -> DTO (pour renvoyer la réponse)
    VehicleDTO toDto(Vehicle vehicle);
}
