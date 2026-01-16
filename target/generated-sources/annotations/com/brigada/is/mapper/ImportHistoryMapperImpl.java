package com.brigada.is.mapper;

import com.brigada.is.domain.ImportHistory;
import com.brigada.is.dto.response.ImportHistoryResponseDTO;
import com.brigada.is.security.entity.User;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-09T17:04:13+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 18.0.2.1 (Eclipse Adoptium)"
)
public class ImportHistoryMapperImpl implements ImportHistoryMapper {

    @Override
    public ImportHistoryResponseDTO toResponseDTO(ImportHistory e) {
        if ( e == null ) {
            return null;
        }

        ImportHistoryResponseDTO importHistoryResponseDTO = new ImportHistoryResponseDTO();

        importHistoryResponseDTO.setUserId( eUserId( e ) );
        importHistoryResponseDTO.setId( e.getId() );
        importHistoryResponseDTO.setStatus( e.getStatus() );
        importHistoryResponseDTO.setObjectsCount( e.getObjectsCount() );

        return importHistoryResponseDTO;
    }

    private Long eUserId(ImportHistory importHistory) {
        if ( importHistory == null ) {
            return null;
        }
        User user = importHistory.getUser();
        if ( user == null ) {
            return null;
        }
        Long id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
