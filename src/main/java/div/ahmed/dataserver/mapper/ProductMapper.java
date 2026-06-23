package div.ahmed.dataserver.mapper;

import div.ahmed.dataserver.dto.ProductRequestDTO;
import div.ahmed.dataserver.dto.ProductResponseDTO;
import div.ahmed.dataserver.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    Product toEntity(ProductRequestDTO dto);

    ProductResponseDTO toResponseDTO(Product product);

    void updateEntityFromDto(ProductRequestDTO dto, @MappingTarget Product product);
}
