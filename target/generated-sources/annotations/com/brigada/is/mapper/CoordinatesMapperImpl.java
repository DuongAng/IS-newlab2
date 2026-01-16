package com.brigada.is.mapper;

import com.brigada.is.domain.Coordinates;
import com.brigada.is.dto.request.CoordinatesRequestDTO;
import com.brigada.is.dto.response.CoordinatesResponseDTO;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-09T17:04:13+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 18.0.2.1 (Eclipse Adoptium)"
)
public class CoordinatesMapperImpl implements CoordinatesMapper {

    @Override
    public Coordinates toEntity(CoordinatesRequestDTO requestDTO) {
        if ( requestDTO == null ) {
            return null;
        }

        Coordinates coordinates = new Coordinates();

        coordinates.setX( requestDTO.getX() );
        if ( requestDTO.getY() != null ) {
            coordinates.setY( requestDTO.getY().floatValue() );
        }

        return coordinates;
    }

    @Override
    public CoordinatesResponseDTO toResponseDTO(Coordinates coordinates) {
        if ( coordinates == null ) {
            return null;
        }

        CoordinatesResponseDTO coordinatesResponseDTO = new CoordinatesResponseDTO();

        coordinatesResponseDTO.setId( coordinates.getId() );
        coordinatesResponseDTO.setX( coordinates.getX() );
        coordinatesResponseDTO.setY( coordinates.getY() );

        return coordinatesResponseDTO;
    }

    @Override
    public void updateCoordinates(CoordinatesRequestDTO requestDTO, Coordinates e) {
        if ( requestDTO == null ) {
            return;
        }

        e.setX( requestDTO.getX() );
        if ( requestDTO.getY() != null ) {
            e.setY( requestDTO.getY().floatValue() );
        }
        else {
            e.setY( null );
        }
    }
}
