package com.travel.location.service;

import com.travel.location.dto.LocationResponseDTO;

public interface LocationService {

    /**
     * @param location Location sent via input parameters
     * @return Details of the location received in the input parameters
     */
    LocationResponseDTO fetchLocationDetails(String location);
}
