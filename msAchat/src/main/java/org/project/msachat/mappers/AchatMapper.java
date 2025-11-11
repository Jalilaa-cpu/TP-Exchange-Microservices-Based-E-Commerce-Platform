//package org.project.msachat.mappers;
//
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//import org.mapstruct.ReportingPolicy;
//import org.project.msachat.dto.AchatReq;
//import org.project.msachat.dto.AchatResp;
//import org.project.msachat.entities.Achat;
//
//@Mapper(componentModel = "spring",unmappedSourcePolicy = ReportingPolicy.IGNORE)
//public interface AchatMapper {
//    Achat toEntity(AchatReq achatReq);
//
//    @Mapping(target = "achat", ignore = true)
//    AchatResp toDto(Achat achat);
//}
