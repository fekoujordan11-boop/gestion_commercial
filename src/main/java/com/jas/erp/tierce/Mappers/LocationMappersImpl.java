package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.LocationDTO;
import com.jas.erp.tierce.model.Location;
import com.jas.erp.tierce.model.Person;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class LocationMappersImpl implements LocationMappers {

    @Override
    public Location mapToDto(LocationDTO locationDTO, Person person) {
        if ( locationDTO == null && person == null ) {
            return null;
        }

        Location location = new Location();

        if ( locationDTO != null ) {
            location.setLocationId( locationDTO.getLocationId() );
            location.setAddresse( locationDTO.getAddresse() );
            location.setCity( locationDTO.getCity() );
            location.setCountry( locationDTO.getCountry() );
            location.setPhoneIndicator( locationDTO.getPhoneIndicator() );
            location.setPostalCode( locationDTO.getPostalCode() );
            location.setGeographicalArea( locationDTO.getGeographicalArea() );
            location.setStatuts( locationDTO.getStatuts() );
        }
        location.setPerson( person );

        return location;
    }

    @Override
    public Location mapToUpdate(LocationDTO locationDTO, Location location, Person person) {
        if ( locationDTO == null && person == null ) {
            return location;
        }

        if ( locationDTO != null ) {
            location.setAddresse( locationDTO.getAddresse() );
            location.setCity( locationDTO.getCity() );
            location.setCountry( locationDTO.getCountry() );
            location.setPhoneIndicator( locationDTO.getPhoneIndicator() );
            location.setPostalCode( locationDTO.getPostalCode() );
            location.setGeographicalArea( locationDTO.getGeographicalArea() );
        }
        location.setPerson( person );

        return location;
    }
}
