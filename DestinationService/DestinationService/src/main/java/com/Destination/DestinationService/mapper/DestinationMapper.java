package com.Destination.DestinationService.mapper;

import com.Destination.DestinationService.Document.DestinationDocument;
import com.Destination.DestinationService.Dto.DestinationSearchResponse;
import com.Destination.DestinationService.Dto.Destinationdto;
import com.Destination.DestinationService.Entities.Destination;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DestinationMapper {
    DestinationSearchResponse toResponse(DestinationDocument doc);
    Destinationdto toResponse2(Destination destination);
}
