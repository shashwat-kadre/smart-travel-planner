package com.travel.trip.service;

import com.travel.trip.dto.trip.TripRequestDTO;
import com.travel.trip.dto.trip.TripResponseDTO;

public interface TripService {

    /**
     * @param request Trip Request Object containing Trip Details including User Data
     * @return Trip Creation Response
     */
    TripResponseDTO createTrip(TripRequestDTO request);

    /**
     * @param tripId Unique Trip ID by which Trip Details are fetched
     * @return Trip Details
     */
    TripResponseDTO fetchTripDetails(Long tripId);
}
