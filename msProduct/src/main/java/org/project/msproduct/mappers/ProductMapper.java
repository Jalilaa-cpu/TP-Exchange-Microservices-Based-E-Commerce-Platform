package org.project.msproduct.mappers;

import org.mapstruct.ReportingPolicy;
//import org.project.msproduct.dto.AchatsDeProduitsDto;
import org.project.msproduct.dto.ProductReq;
import org.project.msproduct.dto.ProductResp;
import org.project.msproduct.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {
    Product toEntity(ProductReq  productReq);
    ProductResp toResp(Product product);

//    @Mapping(target = "achats", ignore = true)
//    AchatsDeProduitsDto toDtoAchatsDeProduits(Product product);
}
